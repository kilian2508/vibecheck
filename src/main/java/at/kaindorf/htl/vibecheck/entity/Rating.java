package at.kaindorf.htl.vibecheck.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Rating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int stars;

    @Column(length = 1000)
    private String comment;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

    public Rating(int stars, String comment, LocalDateTime createdAt) {
        this.stars = stars;
        this.comment = comment;
        this.createdAt = createdAt;
    }

    public void setEvent(Event event) {
        this.event = event;
    }
}

