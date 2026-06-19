package at.kaindorf.htl.vibecheck.repository;

import at.kaindorf.htl.vibecheck.entity.Artist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ArtistRepository extends JpaRepository<Artist, Long> {
}
