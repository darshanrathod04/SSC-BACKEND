package platform.modules.certificate.service;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import platform.common.error.BusinessException;
import platform.common.error.ErrorCode;
import platform.modules.certificate.dto.CertificateResponse;
import platform.modules.certificate.dto.CreateCertificateRequest;
import platform.modules.certificate.entity.Certificate;
import platform.modules.certificate.repository.CertificateRepository;

@Service
public class CertificateServiceImpl implements CertificateService {

    private static final Logger log = LoggerFactory.getLogger(CertificateServiceImpl.class);

    private final CertificateRepository certificateRepository;

    public CertificateServiceImpl(CertificateRepository certificateRepository) {
        this.certificateRepository = certificateRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CertificateResponse> getCertificates(Long studentId) {
        List<Certificate> certificates =
                studentId != null
                        ? certificateRepository.findByStudentIdOrderByPublishedAtDesc(studentId)
                        : certificateRepository.findAll();

        return certificates.stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CertificateResponse getCertificateById(Long id) {
        return certificateRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND, "Certificate not found"));
    }

    @Override
    @Transactional
    public CertificateResponse issueCertificate(CreateCertificateRequest request) {
        Certificate certificate = new Certificate();

        certificate.setTitle(request.getTitle());
        certificate.setIssuer(request.getIssuer());
        certificate.setCategory(request.getCategory());
        certificate.setIssueDate(request.getIssueDate());
        certificate.setCredentialId(
                request.getCredentialId() != null && !request.getCredentialId().isBlank()
                        ? request.getCredentialId()
                        : generateCredentialId(request.getTitle()));
        certificate.setStudentId(request.getStudentId());
        certificate.setStudentName(request.getStudentName());
        certificate.setXpEarned(request.getXpEarned());
        certificate.setVerified(request.getVerified());
        certificate.setFeatured(request.getFeatured());
        certificate.setSkills(joinLines(request.getSkills()));
        certificate.setDescription(request.getDescription());

        Certificate saved = certificateRepository.save(certificate);
        log.info("Certificate issued: '{}' for {} (credential={})",
                saved.getTitle(), saved.getStudentName(), saved.getCredentialId());

        return toResponse(saved);
    }

    // ---------- helpers ----------

    /** Human-readable unique credential id, e.g. SCC-JAVABACK-7F3A21 */
    private String generateCredentialId(String title) {
        String prefix = title == null || title.isBlank()
                ? "SCC"
                : title.replaceAll("[^A-Za-z]", "").substring(0, Math.min(8, title.length())).toUpperCase(Locale.ROOT);

        String suffix = UUID.randomUUID().toString()
                .replace("-", "")
                .substring(0, 6)
                .toUpperCase(Locale.ROOT);

        return "SCC-" + prefix + "-" + suffix;
    }

    private List<String> splitLines(String raw) {
        if (raw == null || raw.isBlank()) {
            return List.of();
        }
        return Arrays.stream(raw.split("\\r?\\n|,"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }

    private String joinLines(List<String> items) {
        if (items == null || items.isEmpty()) {
            return null;
        }
        return String.join("\n", items);
    }

    private CertificateResponse toResponse(Certificate entity) {
        CertificateResponse response = new CertificateResponse();

        response.setId(entity.getId());
        response.setTitle(entity.getTitle());
        response.setIssuer(entity.getIssuer());
        response.setCategory(entity.getCategory());
        response.setIssueDate(entity.getIssueDate());
        response.setCredentialId(entity.getCredentialId());
        response.setStudentId(entity.getStudentId());
        response.setStudentName(entity.getStudentName());
        response.setXpEarned(entity.getXpEarned());
        response.setVerified(Boolean.TRUE.equals(entity.getVerified()));
        response.setFeatured(Boolean.TRUE.equals(entity.getFeatured()));
        response.setSkills(splitLines(entity.getSkills()));
        response.setDescription(entity.getDescription());

        return response;
    }
}