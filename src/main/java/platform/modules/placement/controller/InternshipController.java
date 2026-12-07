package platform.modules.placement.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import platform.modules.placement.dto.CreateInternshipRequest;
import platform.modules.placement.dto.InternshipResponse;
import platform.modules.placement.service.InternshipService;
import platform.modules.student.dto.StudentSummaryResponse;

@RestController
@RequestMapping("/api/internships")
public class InternshipController {

    private final InternshipService internshipService;

    public InternshipController(InternshipService internshipService) {
        this.internshipService = internshipService;
    }

    /** Market listing - consumed by website and mobile app. */
    @GetMapping
    public ResponseEntity<List<InternshipResponse>> getAllInternships() {
        return ResponseEntity.ok(internshipService.getAllInternships());
    }

    /** Publishes a new internship (organizer flow). */
    @PostMapping
    public ResponseEntity<InternshipResponse> createInternship(
            @Valid @RequestBody CreateInternshipRequest request) {

        InternshipResponse created = internshipService.saveInternship(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/search")
    public ResponseEntity<List<InternshipResponse>> searchBySkills(
            @RequestParam String techStack) {

        return ResponseEntity.ok(internshipService.findMatchesBySkills(techStack));
    }

    /**
     * Student application. 200 = registered, 400 = already applied,
     * 404 = bad internship/student id.
     */
    @PostMapping("/{id}/apply/{studentId}")
    public ResponseEntity<String> applyForInternship(
            @PathVariable Long id,
            @PathVariable Long studentId) {

        boolean success = internshipService.applyStudentToInternship(id, studentId);

        if (success) {
            return ResponseEntity.ok("Protocol Success: Application Registered.");
        }
        return ResponseEntity.badRequest()
                .body("Identity Conflict: Already applied for this position.");
    }

    /** Registered-students registry for an internship. */
    @GetMapping("/{id}/students")
    public ResponseEntity<List<StudentSummaryResponse>> getInternshipApplicants(
            @PathVariable Long id) {

        return ResponseEntity.ok(internshipService.getApplicants(id));
    }
}