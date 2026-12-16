package study.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "qr_codes")
@Getter @Setter
public class QrCode {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "participant_id")
    @JsonIgnore
    private Participant participant;

    private boolean isUsed = false;
    private LocalDateTime createdAt = LocalDateTime.now();

}