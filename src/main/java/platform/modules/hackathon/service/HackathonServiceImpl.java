package platform.modules.hackathon.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import platform.common.error.BusinessException;
import platform.common.error.ErrorCode;
import platform.modules.hackathon.dto.CreateHackathonRequest;
import platform.modules.hackathon.dto.HackathonResponse;
import platform.modules.hackathon.entity.Hackathon;
import platform.modules.hackathon.repository.HackathonRepository;

@Service
public class HackathonServiceImpl implements HackathonService {

    private static final Logger log = LoggerFactory.getLogger(HackathonServiceImpl.class);

    /** Registration deadlines within this many days count as "Closing Soon". */
    private static final long CLOSING_SOON_DAYS = 7;

    private static final DateTimeFormatter DEADLINE_FORMAT =
            DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    private final HackathonRepository hackathonRepository;

    public HackathonServiceImpl(HackathonRepository hackathonRepository) {
        this.hackathonRepository = hackathonRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<HackathonResponse> getAllHackathons() {
        return hackathonRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public HackathonResponse getHackathonById(Long id) {
        return hackathonRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND, "Hackathon not found"));
    }

    @Override
    @Transactional
    public HackathonResponse createHackathon(CreateHackathonRequest request) {
        Hackathon hackathon = new Hackathon();

        hackathon.setTitle(request.getTitle());
        hackathon.setOrganizer(request.getOrganizer());
        hackathon.setLocation(request.getLocation());
        hackathon.setMode(request.getMode());
        hackathon.setCategory(request.getCategory());
        hackathon.setStartDate(request.getStartDate());
        hackathon.setEndDate(request.getEndDate());
        hackathon.setRegistrationDeadline(request.getRegistrationDeadline());
        hackathon.setMaxTeamSize(request.getMaxTeamSize());
        hackathon.setPrizePool(request.getPrizePool());
        hackathon.setDescription(request.getDescription());
        hackathon.setTracks(joinLines(request.getTracks()));
        hackathon.setSkills(joinLines(request.getSkills()));
        hackathon.setEligibility(joinLines(request.getEligibility()));
        hackathon.setRules(joinLines(request.getRules()));
        hackathon.setJudgingCriteria(joinLines(request.getJudgingCriteria()));
        hackathon.setPrizes(joinLines(request.getPrizes()));
        hackathon.setBenefits(joinLines(request.getBenefits()));
        hackathon.setFeatured(request.getFeatured());

        Hackathon saved = hackathonRepository.save(hackathon);
        log.info("Hackathon published: '{}' (id={})", saved.getTitle(), saved.getId());

        return toResponse(saved);
    }

    // ---------- mapping ----------

    private HackathonResponse toResponse(Hackathon entity) {
        HackathonResponse response = new HackathonResponse();

        response.setId(entity.getId());
        response.setTitle(entity.getTitle());
        response.setOrganizer(entity.getOrganizer());
        response.setLocation(entity.getLocation());
        response.setMode(entity.getMode());
        response.setCategory(entity.getCategory());
        response.setStartDate(entity.getStartDate());
        response.setEndDate(entity.getEndDate());
        response.setRegistrationDeadline(entity.getRegistrationDeadline());
        response.setMaxTeamSize(entity.getMaxTeamSize());
        response.setPrizePool(entity.getPrizePool());
        response.setDescription(entity.getDescription());
        response.setTracks(splitLines(entity.getTracks()));
        response.setSkills(splitLines(entity.getSkills()));
        response.setEligibility(splitLines(entity.getEligibility()));
        response.setRules(splitLines(entity.getRules()));
        response.setJudgingCriteria(splitLines(entity.getJudgingCriteria()));
        response.setPrizes(splitLines(entity.getPrizes()));
        response.setBenefits(splitLines(entity.getBenefits()));
        response.setFeatured(Boolean.TRUE.equals(entity.getFeatured()));

        LocalDateTime deadline = parseDeadline(entity.getRegistrationDeadline());
        response.setDeadlineDays(daysUntil(deadline));
        response.setStatus(deriveStatus(deadline));

        return response;
    }

    // ---------- helpers ----------

    private LocalDateTime parseDeadline(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        try {
            return LocalDateTime.parse(raw, DEADLINE_FORMAT);
        } catch (Exception ex) {
            return null; // unparseable deadline -> treated as always open
        }
    }

    private long daysUntil(LocalDateTime deadline) {
        if (deadline == null) {
            return -1; // unknown
        }
        return Duration.between(LocalDateTime.now(), deadline).toDays();
    }

    private String deriveStatus(LocalDateTime deadline) {
        if (deadline == null) {
            return "Open";
        }
        if (!deadline.isAfter(LocalDateTime.now())) {
            return "Closed";
        }
        return daysUntil(deadline) <= CLOSING_SOON_DAYS ? "Closing Soon" : "Open";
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