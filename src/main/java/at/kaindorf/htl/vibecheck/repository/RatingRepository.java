package at.kaindorf.htl.vibecheck.repository;

import at.kaindorf.htl.vibecheck.entity.Rating;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RatingRepository extends JpaRepository<Rating, Long> {
}
