package at.kaindorf.htl.vibecheck.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Artist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String description;
    private String imageUrl;

    @ManyToMany(mappedBy = "artists")
    private Set<Event> events = new HashSet<>();

    public String getName() {
        return firstName + " " + lastName;
    }

}

