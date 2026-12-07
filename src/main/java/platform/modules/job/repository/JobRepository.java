package platform.modules.job.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import platform.modules.job.entity.Job;

public interface JobRepository extends JpaRepository<Job, Long> {
}