package healthcare_management_system.test_application.repository;

import healthcare_management_system.test_application.model.Patients;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patients,Integer> {
    Optional<Patients> findByEmail(String email);
    Optional<Patients> findByGoogleEmail(String googleEmail);
}
