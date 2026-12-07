package platform.modules.hackathon.controller;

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

import platform.modules.hackathon.dto.CreateHackathonRequest;
import platform.modules.hackathon.dto.HackathonResponse;
import platform.modules.hackathon.service.HackathonService;

@RestController
@RequestMapping("/api/hackathons")
public class HackathonController {

    private final HackathonService hackathonService;

    public HackathonController(HackathonService hackathonService) {
        this.hackathonService = hackathonService;
    }

    /** Market listing - consumed by website and mobile app. */
    @GetMapping
    public ResponseEntity<List<HackathonResponse>> getAllHackathons() {
        return ResponseEntity.ok(hackathonService.getAllHackathons());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HackathonResponse> getHackathon(@PathVariable Long id) {
        return ResponseEntity.ok(hackathonService.getHackathonById(id));
    }

    /** Publishes a new hackathon (organizer/admin flow). */
    @PostMapping
    public ResponseEntity<HackathonResponse> createHackathon(
            @Valid @RequestBody CreateHackathonRequest request) {

        HackathonResponse created = hackathonService.createHackathon(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}