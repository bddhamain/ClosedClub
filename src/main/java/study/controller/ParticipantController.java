package study.controller;

import org.springframework.web.bind.annotation.*;
import study.entity.Participant;
import study.service.ParticipantService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/participants")
public class ParticipantController {

    private final ParticipantService participantService;

    public ParticipantController(ParticipantService participantService) {
        this.participantService = participantService;
    }

    // 1. Create a new participant
    // POST http://localhost:8080/api/participants
    @PostMapping
    public Participant createParticipant(@RequestBody Participant participant) {
        return participantService.createParticipant(participant);
    }

    // 2. Get all participants
    // GET http://localhost:8080/api/participants
    @GetMapping
    public List<Participant> getAll() {
        return participantService.getAllParticipants();
    }

    // 3. Get one participant
    // GET http://localhost:8080/api/participants/{id}
    @GetMapping("/{id}")
    public Participant getById(@PathVariable UUID id) {
        return participantService.getParticipantById(id);
    }

    // PUT http://localhost:8080/api/participants/{id}
    @PutMapping("/{id}")
    public Participant update(@PathVariable UUID id, @RequestBody Participant participant) {
        return participantService.updateParticipant(id, participant);
    }

    // DELETE http://localhost:8080/api/participants/{id}
    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        participantService.deleteParticipant(id);
    }

}