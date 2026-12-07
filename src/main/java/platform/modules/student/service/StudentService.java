package platform.modules.student.service;

import platform.modules.student.dto.BioUpdateRequest;
import platform.modules.student.dto.SkillRequest;
import platform.modules.student.dto.StudentSummaryResponse;
import platform.modules.audit.entity.SkillAudit;
import platform.modules.student.entity.Student;
import java.util.List;
import java.util.Optional;

public interface StudentService {
    void updateStudentBio(Long userId, BioUpdateRequest bioData);
    void submitToAudit(Long userId, SkillRequest skillRequest);
    List<Student> getAll();
    Student save(Student student);
    List<Student> getTopStudentsByXP();
    List<SkillAudit> getAllPendingAudits();
    void approveAndIssueCertificate(Long auditId);
    
    // This is the clean, correct declaration for your controller
    Optional<Student> findById(Long id);
    
    void addExperiencePoints(Long userId, int points, String taskName);

    // ---------- Phase 2 API-facing operations (DTO based) ----------

    /** Full profile summary incl. live leaderboard rank. */
    StudentSummaryResponse getSummary(Long id);

    /** Top students by XP as API summaries. */
    List<StudentSummaryResponse> getLeaderboard();

    /** Deducts wallet balance; throws INSUFFICIENT_BALANCE when short. */
    StudentSummaryResponse deductBalance(Long id, double amount);

    /** Directly adds XP (admin/wallet flows). */
    StudentSummaryResponse addXpDirect(Long id, int points);
}
