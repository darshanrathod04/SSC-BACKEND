package platform.modules.hackathon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import platform.modules.hackathon.entity.Hackathon;

public interface HackathonRepository extends JpaRepository<Hackathon, Long> {
}