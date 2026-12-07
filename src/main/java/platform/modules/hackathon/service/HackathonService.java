package platform.modules.hackathon.service;

import java.util.List;

import platform.modules.hackathon.dto.CreateHackathonRequest;
import platform.modules.hackathon.dto.HackathonResponse;

/**
 * Hackathon module contract. Controllers depend on this interface only.
 */
public interface HackathonService {

    List<HackathonResponse> getAllHackathons();

    HackathonResponse getHackathonById(Long id);

    HackathonResponse createHackathon(CreateHackathonRequest request);
}