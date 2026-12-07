package platform.modules.certificate.service;

import java.util.List;

import platform.modules.certificate.dto.CreateCertificateRequest;
import platform.modules.certificate.dto.CertificateResponse;

/**
 * Certificate module contract. Controllers depend on this interface only.
 */
public interface CertificateService {

    List<CertificateResponse> getCertificates(Long studentId);

    CertificateResponse getCertificateById(Long id);

    CertificateResponse issueCertificate(CreateCertificateRequest request);
}