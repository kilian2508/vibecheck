package at.kaindorf.htl.vibecheck.repository;

import at.kaindorf.htl.vibecheck.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByArtists_Id(Long artistId);
}
