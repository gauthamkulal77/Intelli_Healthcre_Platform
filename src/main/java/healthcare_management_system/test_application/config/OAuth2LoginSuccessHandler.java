package healthcare_management_system.test_application.config;

import healthcare_management_system.test_application.model.Patients;
import healthcare_management_system.test_application.repository.PatientRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Optional;

@Component
public class OAuth2LoginSuccessHandler implements AuthenticationSuccessHandler {

    private final PatientRepository patientRepository;

    public OAuth2LoginSuccessHandler(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");

        // Try to find patient by googleEmail first, then by regular email
        Optional<Patients> patientOpt = patientRepository.findByGoogleEmail(email);
        if (patientOpt.isEmpty()) {
            patientOpt = patientRepository.findByEmail(email);
        }

        if (patientOpt.isPresent()) {
            // Patient found — link Google email if not already linked
            Patients patient = patientOpt.get();
            if (patient.getGoogleEmail() == null || patient.getGoogleEmail().isEmpty()) {
                patient.setGoogleEmail(email);
                patientRepository.save(patient);
            }

            // Store patient info in session for use across requests
            HttpSession session = request.getSession();
            session.setAttribute("loggedInPatientId", patient.getPatientId());
            session.setAttribute("loggedInPatientName", patient.getFirstName() + " " + patient.getLastName());

            // Redirect to the OAuth landing controller (which sets up model and shows homepage)
            response.sendRedirect("/oauth2/success");
        } else {
            // No patient account found with this email — redirect to account creation
            HttpSession session = request.getSession();
            session.setAttribute("oauth2Email", email);
            session.setAttribute("oauth2Name", name);
            response.sendRedirect("/patient/account-creation?oauth=true&email=" + email + "&name=" + name);
        }
    }
}

