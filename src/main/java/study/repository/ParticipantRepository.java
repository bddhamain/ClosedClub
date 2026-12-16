package study.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import study.entity.Participant;
import java.util.UUID;

public interface ParticipantRepository extends JpaRepository<Participant, UUID> {
    boolean existsByEmail(String email);
}