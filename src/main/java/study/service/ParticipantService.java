package study.service;

import org.springframework.stereotype.Service;
import study.entity.Participant;
import study.repository.ParticipantRepository;

import java.util.List;
import java.util.UUID;

@Service // Service class annotation
public class ParticipantService {

    private final ParticipantRepository participantRepository;

    // Constructor Injection (Spring automatically passes the repository here)
    public ParticipantService(ParticipantRepository participantRepository) {
        this.participantRepository = participantRepository;
    }

    public Participant createParticipant(Participant participant) {
        if (participantRepository.existsByEmail(participant.getEmail())) { // Service-level e-mail uniqueness check
            throw new RuntimeException("Email already exists");
        }
        return participantRepository.save(participant);
    }

    public List<Participant> getAllParticipants() {
        return participantRepository.findAll();
    }

    public Participant getParticipantById(UUID id) {
        return participantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Participant not found"));
    }

    public Participant updateParticipant(UUID id, Participant updated) {
        Participant existing = participantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Participant not found"));

        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setEmail(updated.getEmail());

        if (!existing.getEmail().equals(updated.getEmail())
                && participantRepository.existsByEmail(updated.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        return participantRepository.save(existing);
    }

    public void deleteParticipant(UUID id) {
        if (!participantRepository.existsById(id)) {
            throw new RuntimeException("Participant not found");
        }
        participantRepository.deleteById(id);
    }

}


