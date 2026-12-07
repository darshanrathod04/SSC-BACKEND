package platform.modules.application.service;

import java.util.List;

import platform.modules.application.dto.ApplicationResponse;
import platform.modules.application.dto.CreateApplicationRequest;

/**
 * Application module contract. Controllers depend on this interface only.
 */
public interface ApplicationService {

    List<ApplicationResponse> getApplications(Long studentId);

    /** Full list for admin dashboards (no student filter). */
    List<ApplicationResponse> getAllForAdmin();

    ApplicationResponse apply(CreateApplicationRequest request);

    /** Updates the pipeline status, e.g. by a recruiter/admin. */
    ApplicationResponse updateStatus(Long id, String status);
}