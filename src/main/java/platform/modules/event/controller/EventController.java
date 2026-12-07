package platform.modules.event.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import platform.modules.event.dto.CreateEventRequest;
import platform.modules.event.dto.EventResponse;
import platform.modules.event.service.EventService;
import platform.modules.student.dto.StudentSummaryResponse;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    /** Market listing - consumed by website and mobile app. */
    @GetMapping
    public ResponseEntity<List<EventResponse>> getAllEvents() {
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<EventResponse> getEvent(@PathVariable Long eventId) {
        return ResponseEntity.ok(eventService.getEventById(eventId));
    }

    /** Publishes a new event (organizer/admin flow). */
    @PostMapping
    public ResponseEntity<EventResponse> createEvent(
            @Valid @RequestBody CreateEventRequest request) {

        EventResponse created = eventService.createEvent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /** Registered-students registry for an event. */
    @GetMapping("/{eventId}/students")
    public ResponseEntity<List<StudentSummaryResponse>> getRegisteredStudents(
            @PathVariable Long eventId) {

        return ResponseEntity.ok(eventService.getApplicants(eventId));
    }

    /** Registers a student and awards XP. 200 = ok, 400 = already registered, 404 = bad ids. */
    @PostMapping("/{eventId}/register/{studentId}")
    public ResponseEntity<String> registerStudentToEvent(
            @PathVariable Long eventId,
            @PathVariable Long studentId) {

        boolean success = eventService.registerStudent(eventId, studentId);

        if (success) {
            return ResponseEntity.ok("Protocol Success: Identity registered and XP awarded.");
        }
        return ResponseEntity.badRequest()
                .body("Identity Conflict: Already registered for this conclave.");
    }
}