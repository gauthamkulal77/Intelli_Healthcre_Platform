package healthcare_management_system.test_application.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final OAuth2LoginSuccessHandler oAuth2LoginSuccessHandler;

    public SecurityConfig(OAuth2LoginSuccessHandler oAuth2LoginSuccessHandler) {
        this.oAuth2LoginSuccessHandler = oAuth2LoginSuccessHandler;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Permit ALL existing routes so the app works as before
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll()
            )
            // Disable CSRF for form-based POST requests (existing app doesn't use CSRF tokens)
            .csrf(csrf -> csrf.disable())
            // Add OAuth2 login support
            .oauth2Login(oauth2 -> oauth2
                .loginPage("/patient/login")
                .successHandler(oAuth2LoginSuccessHandler)
            )
            // Allow logout
            .logout(logout -> logout
                .logoutSuccessUrl("/")
                .permitAll()
            );

        return http.build();
    }
}
