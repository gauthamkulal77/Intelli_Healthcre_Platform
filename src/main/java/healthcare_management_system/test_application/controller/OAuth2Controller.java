package healthcare_management_system.test_application.controller;

import healthcare_management_system.test_application.model.Doctor;
import healthcare_management_system.test_application.model.Patients;
import healthcare_management_system.test_application.repository.DoctorRepository;
import healthcare_management_system.test_application.service.PatientService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class OAuth2Controller {

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientController patientController;

    @GetMapping("/oauth2/success")
    public String oauthSuccess(HttpSession session, Model model) {
        Integer patientId = (Integer) session.getAttribute("loggedInPatientId");
        String patientName = (String) session.getAttribute("loggedInPatientName");

        if (patientId == null) {
            return "redirect:/patient/login";
        }

        // Set the patientId for appointment booking (same as normal login flow)
        patientController.patientIdforAppointment = patientId;

        Patients patient = patientService.password(patientId);
        List<Doctor> doctorList = doctorRepository.findAll();

        model.addAttribute("doctorList", doctorList);
        model.addAttribute("patients", patient);
        model.addAttribute("patientName", patientName);

        return "patients-homepage.html";
    }
}

