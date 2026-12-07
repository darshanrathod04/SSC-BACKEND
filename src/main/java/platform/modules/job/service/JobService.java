package platform.modules.job.service;

import java.util.List;

import platform.modules.job.dto.CreateJobRequest;
import platform.modules.job.dto.JobResponse;

/**
 * Job module contract. Controllers depend on this interface only.
 */
public interface JobService {

    List<JobResponse> getAllJobs();

    JobResponse getJobById(Long id);

    JobResponse createJob(CreateJobRequest request);
}