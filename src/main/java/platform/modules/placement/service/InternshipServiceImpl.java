package platform.modules.placement.service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import platform.common.error.BusinessException;
import platform.common.error.ErrorCode;
import platform.modules.placement.dto.CreateInternshipRequest;
import platform.modules.placement.dto.InternshipResponse;
import platform.modules.placement.entity.Internship;
import platform.modules.placement.repository.InternshipRepository;
import platform.modules.student.dto.StudentSummaryMapper;
import platform.modules.student.dto.StudentSummaryResponse;

/**
 * SCC PROTOCOL: INTERNSHIP SERVICE
 * Orchestrates recruitment logic and tech-stack matching for the campus hub.
 */
@Service
public class InternshipServiceImpl implements InternshipService {

    private static final Logger log = LoggerFactory.getLogger(InternshipServiceImpl.class);

    private final InternshipRepository internshipRepository;
    private final StudentSummaryMapper studentSummaryMapper;

    public InternshipServiceImpl(InternshipRepository internshipRepository,
                                 StudentSummaryMapper studentSummaryMapper) {
        this.internshipRepository = internshipRepository;
        this.studentSummaryMapper = studentSummaryMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<InternshipResponse> getAllInternships() {
        return internshipRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public InternshipResponse getInternshipById(Long id) {
        return internshipRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND, "Opportunity ID not found."));
    }

    @Override
    @Transactional
    public InternshipResponse saveInternship(CreateInternshipRequest request) {
        Internship internship = new Internship();

        internship.setTitle(request.getTitle());
        internship.setCompany(request.getCompany());
        internship.setLocation(request.getLocation());
        internship.setDuration(request.getDuration());
        internship.setSkills(request.getSkills());

        Internship saved = internshipRepository.save(internship);
        log.info("Internship published: '{}' at {} (id={})",
                saved.getTitle(), saved.getCompany(), saved.getId());

        return toResponse(saved);
    }

    /**
     * SCC ADVANCED FEATURE: TECH STACK MATCHING
     * Optimized to handle empty student profiles without crashing.
     */
    @Override
    @Transactional(readOnly = true)
    public List<InternshipResponse> findMatchesBySkills(String studentTechStack) {
        // If the student hasn't entered skills yet, show all listings
        if (studentTechStack == null || studentTechStack.trim().isEmpty()) {
            return getAllInternships();
        }

        String searchStack = studentTechStack.toLowerCase().trim();

        return internshipRepository.findAll().stream()
                .filter(i -> i.getSkills() != null &&
                        i.getSkills().toLowerCase().contains(searchStack))
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * SCC APPLICATION PROTOCOL
     * Inserts the (internship, student) link if it does not exist yet.
     */
    @Override
    @Transactional
    public boolean applyStudentToInternship(Long internshipId, Long studentId) {
        int count = internshipRepository.checkIfAlreadyApplied(internshipId, studentId);

        if (count == 0) {
            internshipRepository.registerStudentDirectly(internshipId, studentId);
            log.info("Student {} applied to internship {}", studentId, internshipId);
            return true;
        }

        return false; // already applied
    }

    /**
     * SCC AUDIT ENGINE: student list for a specific internship.
     */
    @Override
    @Transactional(readOnly = true)
    public List<StudentSummaryResponse> getApplicants(Long internshipId) {
        return internshipRepository.findStudentsByInternshipId(internshipId).stream()
                .map(studentSummaryMapper::toSummary)
                .toList();
    }

    private InternshipResponse toResponse(Internship internship) {
        InternshipResponse response = new InternshipResponse();

        response.setId(internship.getId());
        response.setTitle(internship.getTitle());
        response.setCompany(internship.getCompany());
        response.setLocation(internship.getLocation());
        response.setDuration(internship.getDuration());
        response.setPublishedAt(internship.getPublishedAt());

        String rawSkills = internship.getSkills();
        response.setSkills(rawSkills == null || rawSkills.isBlank()
                ? List.of()
                : Arrays.stream(rawSkills.split(","))
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .toList());

        return response;
    }
}