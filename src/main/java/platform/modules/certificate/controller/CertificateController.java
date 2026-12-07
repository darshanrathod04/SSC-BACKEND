package platform.modules.certificate.controller;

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

import platform.modules.certificate.dto.CertificateResponse;
import platform.modules.certificate.dto.CreateCertificateRequest;
import platform.modules.certificate.service.CertificateService;

@RestController
@RequestMapping("/api/certificates")
public class CertificateController {

    private final CertificateService certificateService;

    public CertificateController(CertificateService certificateService) {
        this.certificateService = certificateService;
    }

    /**
     * All certificates, or one student's when ?studentId= is provided.
     * Consumed by website and mobile app.
     */
    @GetMapping
    public ResponseEntity<List<CertificateResponse>> getCertificates(
            @RequestParam(required = false) Long studentId) {

        return ResponseEntity.ok(certificateService.getCertificates(studentId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CertificateResponse> getCertificate(@PathVariable Long id) {
        return ResponseEntity.ok(certificateService.getCertificateById(id));
    }

    /** Issues a new certificate (admin flow). */
    @PostMapping
    public ResponseEntity<CertificateResponse> issueCertificate(
            @Valid @RequestBody CreateCertificateRequest request) {

        CertificateResponse created = certificateService.issueCertificate(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}