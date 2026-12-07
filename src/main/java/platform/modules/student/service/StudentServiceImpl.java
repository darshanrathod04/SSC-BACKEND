package platform.modules.student.service;


import platform.modules.student.dto.BioUpdateRequest;
import platform.modules.student.dto.SkillRequest;
import platform.modules.student.dto.StudentSummaryMapper;
import platform.modules.student.dto.StudentSummaryResponse;
import platform.modules.admin.entity.ActivityLog;
import platform.modules.student.entity.Student;
import platform.modules.audit.entity.SkillAudit;
import platform.modules.audit.repository.ActivityLogRepository;
import platform.common.error.BusinessException;
import platform.common.error.ErrorCode;
import platform.modules.student.repository.StudentRepository;
import platform.modules.audit.repository.SkillAuditRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional; // CRITICAL: Added for findById
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired // FIX: You were missing this injection
    private ActivityLogRepository activityLogRepository;

    @Autowired
    private SkillAuditRepository skillAuditRepository;

    @Autowired
    private StudentSummaryMapper studentSummaryMapper;

    // 1. FIXED: Implemented findById to satisfy the interface contract
    @Override
    public Optional<Student> findById(Long id) {
        // Returns Optional to allow the Controller to use .map()
        return studentRepository.findById(id);
    }

    @Override
    public void updateStudentBio(Long userId, BioUpdateRequest bioData) {
        Student student = studentRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Student Node Not Found"));
        student.setEmail(bioData.getEmail());
        student.setEducation(bioData.getEducation());
        student.setBio(bioData.getBio());
        studentRepository.save(student);
    }

    @Override
    public void submitToAudit(Long userId, SkillRequest skillRequest) {
        SkillAudit audit = new SkillAudit();
        audit.setUserId(userId);
        audit.setSkillName(skillRequest.getSkillName());
        audit.setSkillLevel(skillRequest.getSkillLevel());
        audit.setStatus("PENDING");
        skillAuditRepository.save(audit);
    }

    @Override
    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student save(Student student) {
        return studentRepository.save(student);
    }

    // 2. FIXED: Corrected sorting to use getExperiencePoints()
    @Override
    public List<Student> getTopStudentsByXP() {
        return studentRepository.findAll()
                .stream()
                .sorted((s1, s2) -> Integer.compare(s2.getExperiencePoints(), s1.getExperiencePoints()))
                .limit(5)
                .collect(Collectors.toList());
    }

    @Override
    public List<SkillAudit> getAllPendingAudits() {
        return skillAuditRepository.findByStatus("PENDING");
    }

    @Override
    public void approveAndIssueCertificate(Long auditId) {
        SkillAudit audit = skillAuditRepository.findById(auditId)
            .orElseThrow(() -> new RuntimeException("Audit Node Not Found"));
        audit.setStatus("VERIFIED");
        skillAuditRepository.save(audit);
    }
@Override
public void addExperiencePoints(Long userId, int points, String taskName) {
    // 1. Aaj ki date nikaalna (Daily reset ke liye)
    LocalDateTime startOfToday = LocalDate.now().atStartOfDay();

    // 2. ActivityLog mein check karna: Kya Sahil ne yeh task aaj kiya hai?
   boolean alreadyDone = activityLogRepository.existsByUserIdAndDescriptionAndTimestampAfter(
            userId, "COMPLETED_TASK: " + taskName, startOfToday
        );

    if (alreadyDone) {
        throw new RuntimeException("Task already completed for this cycle.");
    }

    // Update XP safely
    Student student = studentRepository.findById(userId).orElseThrow();
    int currentXP = (student.getExperiencePoints() != null) ? student.getExperiencePoints() : 0;
    student.setExperiencePoints(currentXP + points);
    studentRepository.save(student);

    // Log with Name for ReportService (Line 30 fix)
    ActivityLog log = new ActivityLog();
    log.setUserId(userId);
    log.setUserName(student.getFullName()); // Sets Sahil Chavhan
    log.setDescription("COMPLETED_TASK: " + taskName);
    log.setType("XP_GAIN");
    log.setTimestamp(LocalDateTime.now());
    activityLogRepository.save(log);
}

    // ---------- Phase 2 API-facing operations ----------

    @Override
    @Transactional(readOnly = true)
    public StudentSummaryResponse getSummary(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND, "Student not found"));

        long rank = studentRepository.countByExperiencePointsGreaterThan(
                student.getExperiencePoints()) + 1;

        return studentSummaryMapper.toSummary(student, rank);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentSummaryResponse> getLeaderboard() {
        List<Student> top = getTopStudentsByXP();

        java.util.ArrayList<StudentSummaryResponse> result = new java.util.ArrayList<>();
        long rank = 1;
        for (Student student : top) {
            result.add(studentSummaryMapper.toSummary(student, rank++));
        }
        return result;
    }

    @Override
    @Transactional
    public StudentSummaryResponse deductBalance(Long id, double amount) {
        if (amount < 0) {
            throw new BusinessException(ErrorCode.BUSINESS_RULE_VIOLATION,
                    "Deduction amount cannot be negative.");
        }

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND, "Student not found"));

        double balance = student.getBalance() != null ? student.getBalance() : 0.0;
        if (balance < amount) {
            throw new BusinessException(ErrorCode.INSUFFICIENT_BALANCE, "INSUFFICIENT CREDITS");
        }

        student.setBalance(balance - amount);
        Student saved = studentRepository.save(student);
        return studentSummaryMapper.toSummary(saved);
    }

    @Override
    @Transactional
    public StudentSummaryResponse addXpDirect(Long id, int points) {
        if (points <= 0) {
            throw new BusinessException(ErrorCode.BUSINESS_RULE_VIOLATION,
                    "XP value must be positive.");
        }

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND, "Student not found"));

        student.setExperiencePoints(student.getExperiencePoints() + points);
        Student saved = studentRepository.save(student);

        long rank = studentRepository.countByExperiencePointsGreaterThan(
                saved.getExperiencePoints()) + 1;

        return studentSummaryMapper.toSummary(saved, rank);
    }
}