package platform.modules.certificate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import platform.modules.certificate.entity.Certificate;

import java.util.List;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {

    List<Certificate> findByStudentIdOrderByPublishedAtDesc(Long studentId);
}