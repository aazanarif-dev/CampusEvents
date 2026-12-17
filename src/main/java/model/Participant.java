package model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "participants")

public class Participant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @OneToMany(

            mappedBy = "participant",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )

    private List<Registration> registrations = new ArrayList<>();

    // Con estos dos métodos abajo de este coment guardo y quito
    // la inscripción en la lista y actualizo su participante a la vez

    public void addRegistration(Registration registration) {
        registrations.add(registration);
        registration.setParticipant(this);
    }

    public void removeRegistration(Registration registration) {
        registrations.remove(registration);
        registration.setParticipant(null);
    }
}