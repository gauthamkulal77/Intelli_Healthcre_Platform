# ============================================
# Stage 1: Build the application
# ============================================
FROM eclipse-temurin:21-jdk-jammy AS builder

WORKDIR /app

# Copy Maven wrapper and config first (for dependency caching)
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# Fix line endings (Windows → Unix), make executable,
# and ensure Maven wrapper can download Maven itself
RUN sed -i 's/\r$//' mvnw && chmod +x mvnw

# Download dependencies only (cached unless pom.xml changes)
RUN ./mvnw dependency:go-offline -B \
    -Dspring-ai.version=1.0.0-M1

# Copy source code
COPY src ./src

# Build the fat JAR (skip tests for faster builds)
RUN ./mvnw package -DskipTests -B

# ============================================
# Stage 2: Run the application (minimal image)
# ============================================
FROM eclipse-temurin:21-jre-jammy

WORKDIR /app

# Install curl for health checks
RUN apt-get update && \
    apt-get install -y --no-install-recommends curl && \
    rm -rf /var/lib/apt/lists/*

# Create non-root user for security
RUN groupadd -r appuser && useradd -r -g appuser -s /bin/false appuser

# Copy the built JAR from the builder stage
COPY --from=builder /app/target/*.jar app.jar

# Set ownership
RUN chown -R appuser:appuser /app

USER appuser

# Expose the application port
EXPOSE 9090

# Health check — hit the root page
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
  CMD curl -f http://localhost:9090/ || exit 1

# JVM tuning for containers + run
ENTRYPOINT ["java", \
  "-XX:+UseContainerSupport", \
  "-XX:MaxRAMPercentage=75.0", \
  "-Djava.security.egd=file:/dev/./urandom", \
  "-jar", "app.jar"]
