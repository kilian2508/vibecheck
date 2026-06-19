package at.kaindorf.htl.vibecheck.service;

import at.kaindorf.htl.vibecheck.dto.RatingDto;
import at.kaindorf.htl.vibecheck.dto.RatingRequestDto;
import at.kaindorf.htl.vibecheck.entity.Event;
import at.kaindorf.htl.vibecheck.entity.Rating;
import at.kaindorf.htl.vibecheck.exception.ResourceNotFoundException;
import at.kaindorf.htl.vibecheck.repository.EventRepository;
import at.kaindorf.htl.vibecheck.repository.RatingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RatingService {

    private final RatingRepository ratingRepository;
    private final EventRepository eventRepository;

    @Transactional(readOnly = true)
    public List<RatingDto> getRatingsByEvent(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id " + eventId));
        
        return event.getRatings().stream()
                .map(this::mapToDto)
                .sorted(Comparator.comparing(RatingDto::createdAt).reversed())
                .toList();
    }

    @Transactional
    public RatingDto addRating(Long eventId, RatingRequestDto dto) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id " + eventId));

        Rating rating = new Rating();
        rating.setStars(dto.stars());
        rating.setComment(dto.comment());
        rating.setCreatedAt(LocalDateTime.now());
        
        event.addRating(rating);
        
        rating = ratingRepository.save(rating);
        
        return mapToDto(rating);
    }

    private RatingDto mapToDto(Rating rating) {
        return new RatingDto(
                rating.getId(),
                rating.getStars(),
                rating.getComment(),
                rating.getCreatedAt()
        );
    }
}
