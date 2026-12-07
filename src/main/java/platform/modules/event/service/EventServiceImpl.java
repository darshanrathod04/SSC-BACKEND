package platform.modules.event.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import platform.common.error.BusinessException;
import platform.common.error.ErrorCode;
import platform.modules.event.dto.CreateEventRequest;
import platform.modules.event.dto.EventResponse;
import platform.modules.event.entity.Event;
import platform.modules.event.repository.EventRepository;
import platform.modules.student.dto.StudentSummaryMapper;
import platform.modules.student.dto.StudentSummaryResponse;
import platform.modules.student.repository.StudentRepository;

@Service
public class EventServiceImpl implements EventService {

    private static final Logger log = LoggerFactory.getLogger(EventServiceImpl.class);

    /** XP awarded for registering to an event. */
    private static final int EVENT_REGISTRATION_XP = 100;

    private final EventRepository eventRepository;
    private final StudentRepository studentRepository;
    private final StudentSummaryMapper studentSummaryMapper;

    public EventServiceImpl(
            EventRepository eventRepository,
            StudentRepository studentRepository,
            StudentSummaryMapper studentSummaryMapper) {
        this.eventRepository = eventRepository;
        this.studentRepository = studentRepository;
        this.studentSummaryMapper = studentSummaryMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<EventResponse> getAllEvents() {
        return eventRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EventResponse getEventById(Long eventId) {
        return eventRepository.findById(eventId)
                .map(this::toResponse)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND, "Event not found"));
    }

    @Override
    @Transactional
    public EventResponse createEvent(CreateEventRequest request) {
        Event event = new Event();

        event.setTitle(request.getTitle());
        event.setOrganizer(request.getOrganizer());
        event.setDate(request.getDate());
        event.setMode(request.getMode());
        event.setEligibility(request.getEligibility());
        event.setRegistrationLink(request.getRegistrationLink());

        Event saved = eventRepository.save(event);
        log.info("Event published: '{}' by {} (id={})", saved.getTitle(), saved.getOrganizer(), saved.getId());

        return toResponse(saved);
    }

    @Override
    @Transactional
    public boolean registerStudent(Long eventId, Long studentId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND, "Event ID " + eventId + " not found."));

        var student = studentRepository.findById(studentId)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND, "Student ID " + studentId + " not found."));

        if (event.getRegisteredStudents().contains(student)) {
            return false; // duplicate registration
        }

        event.getRegisteredStudents().add(student);

        Integer currentXP = student.getExperiencePoints();
        student.setExperiencePoints((currentXP != null ? currentXP : 0) + EVENT_REGISTRATION_XP);

        studentRepository.save(student);
        eventRepository.save(event);

        log.info("Student {} registered for event {} (+{} XP)", studentId, eventId, EVENT_REGISTRATION_XP);
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentSummaryResponse> getApplicants(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND, "Event ID " + eventId + " not found."));

        // Touch the collection inside the transaction so Hibernate initializes it.
        return event.getRegisteredStudents().stream()
                .map(studentSummaryMapper::toSummary)
                .toList();
    }

    private EventResponse toResponse(Event event) {
        EventResponse response = new EventResponse();

        response.setId(event.getId());
        response.setTitle(event.getTitle());
        response.setOrganizer(event.getOrganizer());
        response.setDate(event.getDate());
        response.setMode(event.getMode());
        response.setEligibility(event.getEligibility());
        response.setRegistrationLink(event.getRegistrationLink());
        response.setRegistrantCount(event.getRegistrantCount());

        return response;
    }
}