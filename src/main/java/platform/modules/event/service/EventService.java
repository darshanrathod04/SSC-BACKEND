package platform.modules.event.service;

import java.util.List;

import platform.modules.event.dto.CreateEventRequest;
import platform.modules.event.dto.EventResponse;
import platform.modules.student.dto.StudentSummaryResponse;

/**
 * Event module contract. Controllers depend on this interface only.
 */
public interface EventService {

    List<EventResponse> getAllEvents();

    EventResponse getEventById(Long eventId);

    EventResponse createEvent(CreateEventRequest request);

    boolean registerStudent(Long eventId, Long studentId);

    List<StudentSummaryResponse> getApplicants(Long eventId);
}