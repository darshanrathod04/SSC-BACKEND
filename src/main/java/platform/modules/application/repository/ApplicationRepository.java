package platform.modules.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import platform.modules.application.entity.Application;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByStudentIdOrderByLastUpdatedAtDesc(Long studentId);

    boolean existsByStudentIdAndOpportunityTypeAndOpportunityId(
            Long studentId, String opportunityType, Long opportunityId);
}