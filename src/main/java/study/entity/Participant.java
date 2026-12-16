package study.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "participants")
@Getter @Setter
public class Participant {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String firstName;
    private String lastName;
    @Column(unique = true, nullable = false) // Unique emails
    private String email;
    private LocalDateTime createdAt = LocalDateTime.now();

    // Связь OneToMany
    @OneToMany(mappedBy = "participant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QrCode> qrCodes;

}