package platform.modules.application.controller;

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

import platform.modules.application.dto.ApplicationResponse;
import platform.modules.application.dto.CreateApplicationRequest;
import platform.modules.application.service.ApplicationService;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    /**
     * A student's application pipeline.
     * Without ?studentId= all applications are returned (admin view).
     */
    @GetMapping
    public ResponseEntity<List<ApplicationResponse>> getApplications(
            @RequestParam(required = false) Long studentId) {

        List<ApplicationResponse> applications =
                studentId != null
                        ? applicationService.getApplications(studentId)
                        : applicationService.getAllForAdmin();

        return ResponseEntity.ok(applications);
    }

    /** Student applies to an opportunity. 409 when already applied. */
    @PostMapping
    public ResponseEntity<ApplicationResponse> apply(
            @Valid @RequestBody CreateApplicationRequest request) {

        ApplicationResponse created = applicationService.apply(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /** Moves an application through the pipeline (recruiter/admin flow). */
    @PostMapping("/{id}/status")
    public ResponseEntity<ApplicationResponse> updateStatus(
            @PathVariable Long id,
            @RequestParam String value) {

        return ResponseEntity.ok(applicationService.updateStatus(id, value));
    }
}