package platform.modules.placement.repository;

import platform.modules.placement.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    boolean existsByStudentEmailAndPartnerEmail(String studentEmail, String partnerEmail);
    List<JobApplication> findByStudentEmail(String studentEmail);
}