# 🏥 CommunityCare Diagnostics — Healthcare Management System

A full-stack **Healthcare Management System** built with **Spring Boot**, **Thymeleaf**, **MySQL**, and **Docker**.  
Manage patients, doctors, appointments, prescriptions, lab tests — all in one place.

---

## 📋 Table of Contents

- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Prerequisites](#-prerequisites)
- [Quick Start with Docker (Recommended)](#-quick-start-with-docker-recommended)
- [Manual Setup (Without Docker)](#-manual-setup-without-docker)
- [Setting Up Gmail for OTP & Notifications](#-setting-up-gmail-for-otp--notifications)
- [Setting Up Google OAuth (Sign in with Google)](#-setting-up-google-oauth-sign-in-with-google)
- [Port Configuration](#-port-configuration)
- [Project Structure](#-project-structure)
- [User Roles](#-user-roles)
- [Troubleshooting](#-troubleshooting)

---

## ✨ Features

| Module | Features |
|---|---|
| **Patient** | Account creation with OTP email verification, Login (ID + Password), Google OAuth Sign-In, View prescriptions, Book lab tests, View medical records |
| **Doctor** | Account creation with OTP email verification, Login, View appointments, Write prescriptions, View patient history |
| **Receptionist** | Login, Schedule appointments, Book lab tests for patients, Manage front desk operations |
| **Laboratory** | Login, Manage 7 types of lab tests (CBC, Coagulation, Dengue, Kidney, Lipid, Liver, Thyroid), View and update test results |
| **AI Assistant** | Medicine composition lookup powered by Ollama (Llama 3.2) |
| **Security** | Spring Security, Google OAuth2, Email OTP verification |

---

## 🛠 Tech Stack

| Layer | Technology |
|---|---|
| Backend | Java 18, Spring Boot 3.3.1 |
| Frontend | Thymeleaf (Server-side rendering) |
| Database | MySQL 8.0 |
| Security | Spring Security, Google OAuth2 |
| Email | Gmail SMTP (JavaMailSender) |
| AI | Spring AI + Ollama (Llama 3.2) |
| Build Tool | Maven |
| Containerization | Docker, Docker Compose |

---

## 📦 Prerequisites

### For Docker Setup (Recommended)
- [Docker Desktop](https://www.docker.com/products/docker-desktop/) installed and running
- That's it! Docker handles everything else.

### For Manual Setup
- [Java JDK 18+](https://www.oracle.com/java/technologies/javase/jdk18-archive-downloads.html)
- [MySQL 8.0](https://dev.mysql.com/downloads/mysql/)
- [Maven](https://maven.apache.org/download.cgi) (or use the included Maven wrapper)

---

## 🐳 Quick Start with Docker (Recommended)

This is the easiest way to run the project. Docker will automatically set up MySQL and the Spring Boot app for you.

### Step 1: Clone the Repository

```bash
git clone <your-repo-url>
cd Intelli_Healthcre_Platform
```

### Step 2: Create Your Environment File

Copy the example environment file and fill in your credentials:

```bash
# Linux / macOS
cp .env.example .env

# Windows (PowerShell)
Copy-Item .env.example .env

# Windows (CMD)
copy .env.example .env
```

### Step 3: Edit the `.env` File

Open `.env` in any text editor and fill in your values:

```env
# ── MySQL (these defaults work out of the box) ──
MYSQL_ROOT_PASSWORD=rootpassword
MYSQL_DATABASE=healthcare_system
DB_EXTERNAL_PORT=3307

# ── Gmail SMTP (Required for OTP & email notifications) ──
MAIL_USERNAME=your-email@gmail.com
MAIL_PASSWORD=your-gmail-app-password

# ── Google OAuth2 (Required for "Sign in with Google") ──
GOOGLE_CLIENT_ID=your-google-client-id
GOOGLE_CLIENT_SECRET=your-google-client-secret
```

> **Don't have Gmail App Password or Google OAuth credentials yet?**  
> See the setup guides below: [Gmail Setup](#-setting-up-gmail-for-otp--notifications) | [Google OAuth Setup](#-setting-up-google-oauth-sign-in-with-google)

### Step 4: Build and Run

```bash
docker compose up --build
```

Wait for the logs to show:

```
healthcare-app  | Started TestApplication in X.XXX seconds
```

This may take **3–5 minutes** on the first run (downloading dependencies and building).

### Step 5: Open the App

Open your browser and go to:

```
http://localhost:9091
```

### Step 6: Create Your First Account

Since the database starts empty, you need to create an account:

1. Click **"Get Started"** or go to `http://localhost:9091/patient/account-creation`
2. Fill in your details (name, email, phone, etc.)
3. You'll receive an OTP on your email — enter it to verify
4. Set a password
5. You'll receive a confirmation email with your **Patient ID**
6. Use your **Patient ID + Password** to log in

### Stopping the App

```bash
# Press Ctrl+C in the terminal, or run:
docker compose down
```

### Starting Again (Without Rebuilding)

```bash
# Your data is preserved in the MySQL volume
docker compose up
```

### Full Reset (Delete All Data)

```bash
docker compose down -v
```

---

## 💻 Manual Setup (Without Docker)

If you prefer running without Docker, follow these steps:

### Step 1: Install Prerequisites

- Install **Java JDK 18** or higher
- Install **MySQL 8.0** and make sure it's running

### Step 2: Create the Database

Open MySQL and run:

```sql
CREATE DATABASE healthcare_system;
```

### Step 3: Configure `application.properties`

Edit `src/main/resources/application.properties`:

```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/healthcare_system
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

# Gmail SMTP
spring.mail.username=your-email@gmail.com
spring.mail.password=your-gmail-app-password

# Google OAuth2
spring.security.oauth2.client.registration.google.client-id=your-client-id
spring.security.oauth2.client.registration.google.client-secret=your-client-secret
```

### Step 4: Run the Application

```bash
# Linux / macOS
./mvnw clean spring-boot:run

# Windows
.\mvnw.cmd clean spring-boot:run
```

### Step 5: Open the App

```
http://localhost:9090
```

> **Note:** When running without Docker, the app runs on port **9090** (not 9091).

---

## 📧 Setting Up Gmail for OTP & Notifications

The app sends OTP emails for account verification and confirmation emails. You need a **Gmail App Password** (not your regular Gmail password).

### Step 1: Enable 2-Step Verification

1. Go to [Google Account Security](https://myaccount.google.com/security)
2. Under **"How you sign in to Google"**, click **2-Step Verification**
3. Follow the steps to enable it

### Step 2: Generate an App Password

1. Go to [App Passwords](https://myaccount.google.com/apppasswords)
2. Enter a name like `Healthcare App`
3. Click **Create**
4. Copy the **16-character password** (e.g., `abcd efgh ijkl mnop`)
5. Paste it in your `.env` file as `MAIL_PASSWORD`

```env
MAIL_USERNAME=your-email@gmail.com
MAIL_PASSWORD=abcd efgh ijkl mnop
```

---

## 🔐 Setting Up Google OAuth (Sign in with Google)

This enables the **"Sign in with Google"** button on the patient login page.

### Step 1: Go to Google Cloud Console

1. Visit [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project (or select an existing one)

### Step 2: Enable the API

1. Go to **APIs & Services** → **Library**
2. Search for **"Google+ API"** or **"Google Identity"** and enable it

### Step 3: Create OAuth Credentials

1. Go to **APIs & Services** → **Credentials**
2. Click **"+ CREATE CREDENTIALS"** → **"OAuth client ID"**
3. If prompted, configure the **OAuth consent screen** first:
   - Choose **External** user type
   - Fill in the app name and your email
   - Add scopes: `email`, `profile`, `openid`
   - Add your email as a test user
   - Save and continue

### Step 4: Configure the OAuth Client

1. Application type: **Web application**
2. Name: `Healthcare App` (or anything you like)
3. **Authorized redirect URIs** — add BOTH:
   ```
   http://localhost:9090/login/oauth2/code/google
   http://localhost:9091/login/oauth2/code/google
   ```
   - Port `9090` is for running locally without Docker
   - Port `9091` is for running with Docker
4. Click **Create**

### Step 5: Copy Your Credentials

You'll see your **Client ID** and **Client Secret**. Add them to your `.env` file:

```env
GOOGLE_CLIENT_ID=123456789-xxxxxxxxxxxxxxx.apps.googleusercontent.com
GOOGLE_CLIENT_SECRET=GOCSPX-xxxxxxxxxxxxxxx
```

---

## 🔌 Port Configuration

| Service | Docker Port | Local Port (without Docker) |
|---|---|---|
| Web Application | `http://localhost:9091` | `http://localhost:9090` |
| MySQL Database | `localhost:3307` | `localhost:3306` |

**Port already in use?** Edit the `.env` file:

```env
# Change MySQL external port
DB_EXTERNAL_PORT=3308

# For the app port, edit docker-compose.yml:
# Change "9091:9090" to "YOUR_PORT:9090"
```

---

## 📁 Project Structure

```
Intelli_Healthcre_Platform/
├── src/main/java/.../test_application/
│   ├── config/                  # Security & OAuth2 configuration
│   │   ├── SecurityConfig.java
│   │   └── OAuth2LoginSuccessHandler.java
│   ├── controller/              # Request handlers
│   │   ├── PatientController.java
│   │   ├── DoctorController.java
│   │   ├── AppointmentController.java
│   │   ├── PrescriptionController.java
│   │   ├── ReceptionistController.java
│   │   ├── LaboratoryController.java
│   │   ├── AIController.java
│   │   └── OAuth2Controller.java
│   ├── model/                   # JPA entities
│   │   ├── Patients.java
│   │   ├── Doctor.java
│   │   ├── Appointment.java
│   │   ├── Prescription.java
│   │   ├── Receptionist.java
│   │   ├── LabTechnician.java
│   │   └── ... (7 lab test models)
│   ├── repository/              # Spring Data JPA repositories
│   ├── service/                 # Business logic
│   ├── dto/                     # Data Transfer Objects
│   └── TestApplication.java    # Main entry point
├── src/main/resources/
│   ├── templates/               # Thymeleaf HTML templates
│   │   ├── index.html           # Landing page
│   │   ├── laboratory/          # Lab test pages
│   │   ├── patients/            # Patient lab booking pages
│   │   ├── frontdesk/           # Receptionist pages
│   │   └── ai/                  # AI assistant pages
│   └── application.properties   # App configuration
├── Dockerfile                   # Multi-stage Docker build
├── docker-compose.yml           # MySQL + App orchestration
├── .env.example                 # Environment variables template
├── .dockerignore                # Docker build exclusions
└── pom.xml                      # Maven dependencies
```

---

## 👥 User Roles

### Patient
- **Create Account:** `/patient/account-creation` → OTP verification → set password
- **Login:** `/patient/login` → Enter Patient ID + Password
- **Google Login:** Click "Sign in with Google" on the login page
- **Features:** View homepage with doctor list, view prescriptions, book lab tests

### Doctor
- **Create Account:** `/doctor/account-creation` → OTP verification → set password
- **Login:** `/doctor/login` → Enter Doctor ID + Password
- **Features:** View appointments, write prescriptions, view patient details

### Receptionist
- **Login:** `/receptionist/login` → Enter Receptionist ID + Password
- **Features:** Schedule appointments, book lab tests, manage front desk

### Lab Technician
- **Login:** `/laboratory/login` → Enter Lab Technician ID + Password
- **Features:** Manage lab tests (CBC, Coagulation, Dengue, Kidney, Lipid, Liver, Thyroid)

---

## 🔧 Troubleshooting

### "Port already in use" error
```bash
# Check what's using the port (Windows)
netstat -ano | findstr :9091

# Change the port in docker-compose.yml
# e.g., "9092:9090" instead of "9091:9090"
```

### "Account Holder not found for id" (500 error on login)
This means the database is empty. Create a new account first at `/patient/account-creation`.

### "Client id must not be empty" (App won't start)
Your `.env` file is missing or has empty Google OAuth values. Make sure you've created `.env` from `.env.example` and filled in the Google credentials.

### "redirect_uri_mismatch" (Google OAuth error)
Make sure you've added the correct redirect URI in Google Cloud Console:
- Docker: `http://localhost:9091/login/oauth2/code/google`
- Local: `http://localhost:9090/login/oauth2/code/google`

### Docker build fails on Maven wrapper
```bash
# If mvnw has permission issues, run:
git update-index --chmod=+x mvnw
```

### Reset everything and start fresh
```bash
docker compose down -v
docker compose up --build
```

### OTP emails not arriving
1. Make sure you're using a **Gmail App Password**, not your regular password
2. Check your spam/junk folder
3. Verify 2-Step Verification is enabled on your Google account

---

## 📝 License

This project is for educational and demonstration purposes.

---

**Made with ❤️ using Spring Boot & Docker**
