package platform.modules.placement.service;

import java.util.List;

import platform.modules.placement.dto.CreateInternshipRequest;
import platform.modules.placement.dto.InternshipResponse;
import platform.modules.student.dto.StudentSummaryResponse;

/**
 * Placement (internships) module contract. Controllers depend on this
 * interface only.
 */
public interface InternshipService {

    List<InternshipResponse> getAllInternships();

    InternshipResponse getInternshipById(Long id);

    InternshipResponse saveInternship(CreateInternshipRequest request);

    List<InternshipResponse> findMatchesBySkills(String studentTechStack);

    boolean applyStudentToInternship(Long internshipId, Long studentId);

    List<StudentSummaryResponse> getApplicants(Long internshipId);
}