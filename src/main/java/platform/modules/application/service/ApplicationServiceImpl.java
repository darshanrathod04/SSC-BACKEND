package platform.modules.application.service;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import platform.common.error.BusinessException;
import platform.common.error.ErrorCode;
import platform.modules.application.dto.ApplicationResponse;
import platform.modules.application.dto.CreateApplicationRequest;
import platform.modules.application.entity.Application;
import platform.modules.application.repository.ApplicationRepository;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    private static final Logger log = LoggerFactory.getLogger(ApplicationServiceImpl.class);

    private static final List<String> ALLOWED_STATUSES = Arrays.asList(
            Application.APPLIED,
            Application.UNDER_REVIEW,
            Application.SHORTLISTED,
            Application.INTERVIEW,
            Application.REJECTED,
            Application.ACCEPTED);

    private final ApplicationRepository applicationRepository;

    public ApplicationServiceImpl(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ApplicationResponse> getApplications(Long studentId) {
        return applicationRepository.findByStudentIdOrderByLastUpdatedAtDesc(studentId).stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ApplicationResponse> getAllForAdmin() {
        return applicationRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ApplicationResponse apply(CreateApplicationRequest request) {
        boolean alreadyApplied = applicationRepository.existsByStudentIdAndOpportunityTypeAndOpportunityId(
                request.getStudentId(),
                normalize(request.getOpportunityType()),
                request.getOpportunityId());

        if (alreadyApplied) {
            throw new BusinessException(
                    ErrorCode.DUPLICATE_RESOURCE, "Already applied for this position.");
        }

        Application application = new Application();

        application.setStudentId(request.getStudentId());
        application.setOpportunityType(normalize(request.getOpportunityType()));
        application.setOpportunityId(request.getOpportunityId());
        application.setTitle(request.getTitle());
        application.setCompany(request.getCompany());
        application.setLocation(request.getLocation());
        application.setStatus(Application.APPLIED);

        Application saved = applicationRepository.save(application);
        log.info("Student {} applied to {} '{}' (id={})",
                saved.getStudentId(), saved.getOpportunityType(), saved.getTitle(), saved.getId());

        return toResponse(saved);
    }

    @Override
    @Transactional
    public ApplicationResponse updateStatus(Long id, String status) {
        String normalized = normalizeStatus(status);

        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND, "Application not found"));

        application.setStatus(normalized);
        Application saved = applicationRepository.save(application);

        log.info("Application {} moved to '{}'", id, saved.getStatus());
        return toResponse(saved);
    }

    // ---------- helpers ----------

    private String normalize(String type) {
        return type != null && type.trim().equalsIgnoreCase("Job") ? "Job" : "Internship";
    }

    private String normalizeStatus(String status) {
        if (status == null || status.isBlank()) {
            throw new BusinessException(
                    ErrorCode.VALIDATION_ERROR, "Status is required.");
        }

        return ALLOWED_STATUSES.stream()
                .filter(option -> option.equalsIgnoreCase(status.trim()))
                .findFirst()
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.BUSINESS_RULE_VIOLATION,
                        "Unknown status. Allowed: " + ALLOWED_STATUSES));
    }

    private ApplicationResponse toResponse(Application entity) {
        ApplicationResponse response = new ApplicationResponse();

        response.setId(entity.getId());
        response.setStudentId(entity.getStudentId());
        response.setOpportunityType(entity.getOpportunityType());
        response.setOpportunityId(entity.getOpportunityId());
        response.setTitle(entity.getTitle());
        response.setCompany(entity.getCompany());
        response.setLocation(entity.getLocation());
        response.setStatus(entity.getStatus());
        response.setAppliedAt(entity.getAppliedAt());
        response.setLastUpdatedAt(entity.getLastUpdatedAt());

        return response;
    }
}