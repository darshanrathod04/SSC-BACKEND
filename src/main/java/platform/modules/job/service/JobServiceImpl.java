package platform.modules.job.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import platform.common.error.BusinessException;
import platform.common.error.ErrorCode;
import platform.modules.job.dto.CreateJobRequest;
import platform.modules.job.dto.JobResponse;
import platform.modules.job.entity.Job;
import platform.modules.job.repository.JobRepository;

@Service
public class JobServiceImpl implements JobService {

    private static final Logger log = LoggerFactory.getLogger(JobServiceImpl.class);

    private final JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public List<JobResponse> getAllJobs() {
        return jobRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public JobResponse getJobById(Long id) {
        return jobRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND, "Job not found"));
    }

    @Override
    public JobResponse createJob(CreateJobRequest request) {
        Job job = new Job();

        job.setTitle(request.getTitle());
        job.setCompany(request.getCompany());
        job.setLocation(request.getLocation());
        job.setWorkMode(request.getWorkMode());
        job.setType(request.getType());
        job.setExperience(request.getExperience());
        job.setSalaryMin(request.getSalaryMin());
        job.setSalaryMax(request.getSalaryMax());
        job.setSkills(joinLines(request.getSkills()));
        job.setCategory(request.getCategory());
        job.setDescription(request.getDescription());
        job.setResponsibilities(joinLines(request.getResponsibilities()));
        job.setQualifications(joinLines(request.getQualifications()));
        job.setBenefits(joinLines(request.getBenefits()));
        job.setFeatured(request.getFeatured());

        Job saved = jobRepository.save(job);
        log.info("Job published: '{}' at {} (id={})", saved.getTitle(), saved.getCompany(), saved.getId());

        return toResponse(saved);
    }

    // ---------- mapping ----------

    private JobResponse toResponse(Job job) {
        JobResponse response = new JobResponse();

        response.setId(job.getId());
        response.setTitle(job.getTitle());
        response.setCompany(job.getCompany());
        response.setLocation(job.getLocation());
        response.setWorkMode(job.getWorkMode());
        response.setType(job.getType());
        response.setExperience(job.getExperience());
        response.setSalaryMin(job.getSalaryMin());
        response.setSalaryMax(job.getSalaryMax());
        response.setSalary(buildSalaryLabel(job));
        response.setSkills(splitLines(job.getSkills()));
        response.setPostedDays(countDaysSince(job.getPostedAt()));
        response.setPosted(buildPostedLabel(response.getPostedDays()));
        response.setCategory(job.getCategory());
        response.setDescription(job.getDescription());
        response.setFeatured(Boolean.TRUE.equals(job.getFeatured()));
        response.setResponsibilities(splitLines(job.getResponsibilities()));
        response.setQualifications(splitLines(job.getQualifications()));
        response.setBenefits(splitLines(job.getBenefits()));

        return response;
    }

    private String buildSalaryLabel(Job job) {
        if (job.getSalaryMin() == null && job.getSalaryMax() == null) {
            return "Not disclosed";
        }
        long min = job.getSalaryMin() != null ? job.getSalaryMin() : 0L;
        long max = job.getSalaryMax() != null ? job.getSalaryMax() : min;

        if (max >= 100000) {
            // Indian convention: lakhs, e.g. "Rs 4.5L - Rs 7L"
            return String.format("\u20B9%.1fL - \u20B9%.1fL", min / 100000.0, max / 100000.0);
        }
        return String.format("\u20B9%d - \u20B9%d", min, max);
    }

    private long countDaysSince(LocalDateTime postedAt) {
        if (postedAt == null) {
            return 0;
        }
        return Duration.between(postedAt, LocalDateTime.now()).toDays();
    }

    private String buildPostedLabel(long days) {
        if (days <= 0) {
            return "Today";
        }
        if (days == 1) {
            return "1 day ago";
        }
        return days + " days ago";
    }

    private List<String> splitLines(String raw) {
        if (raw == null || raw.isBlank()) {
            return List.of();
        }
        return Arrays.stream(raw.split("\\r?\\n|,"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }

    private String joinLines(List<String> items) {
        if (items == null || items.isEmpty()) {
            return null;
        }
        return String.join("\n", items);
    }
}