package at.kaindorf.htl.vibecheck.service;

import at.kaindorf.htl.vibecheck.dto.ArtistDto;
import at.kaindorf.htl.vibecheck.dto.EventDetailDto;
import at.kaindorf.htl.vibecheck.dto.EventDto;
import at.kaindorf.htl.vibecheck.dto.RatingDto;
import at.kaindorf.htl.vibecheck.entity.Artist;
import at.kaindorf.htl.vibecheck.entity.Event;
import at.kaindorf.htl.vibecheck.entity.Rating;
import at.kaindorf.htl.vibecheck.exception.ResourceNotFoundException;
import at.kaindorf.htl.vibecheck.repository.ArtistRepository;
import at.kaindorf.htl.vibecheck.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final ArtistRepository artistRepository;

    @Transactional(readOnly = true)
    public Page<EventDto> getAllEvents(Pageable pageable) {

        // Check if we need to sort by the calculated field 'averageRating'
        boolean sortByRating = pageable.getSort().stream()
                .anyMatch(order -> order.getProperty().equals("averageRating"));

        if (sortByRating) {
            // Fetch all events to calculate rating and sort in memory
            List<EventDto> allEvents = eventRepository.findAll().stream()
                    .map(this::mapToDto)
                    .sorted((e1, e2) -> {
                        // Find the sort order for averageRating
                        Sort.Order order = pageable.getSort().getOrderFor("averageRating");
                        int comparison = Double.compare(e1.averageRating(), e2.averageRating());
                        // This assertion documents the developer's assumption that order allows safe access.
                        assert order != null;
                        return order.isAscending() ? comparison : -comparison;
                    })
                    .toList();

            // Perform manual paging on the sorted list
            int start = (int) pageable.getOffset();
            int end = Math.min((start + pageable.getPageSize()), allEvents.size());

            List<EventDto> pagedEvents = (start > allEvents.size())
                    ? List.of()
                    : allEvents.subList(start, end);

            return new PageImpl<>(pagedEvents, pageable, allEvents.size());
        }

        // Standard database sorting for fields like title, location, eventDate
        return eventRepository.findAll(pageable)
                .map(this::mapToDto);
    }


    @Transactional(readOnly = true)
    public EventDetailDto getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id " + id));
        return mapToDetailDto(event);
    }

    @Transactional(readOnly = true)
    public List<EventDto> getEventsByArtist(Long artistId) {
        artistRepository.findById(artistId)
                .orElseThrow(() -> new ResourceNotFoundException("Artist not found with id " + artistId));
        return eventRepository.findByArtists_Id(artistId)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    private EventDto mapToDto(Event event) {
        return new EventDto(
                event.getId(),
                event.getTitle(),
                event.getLocation(),
                event.getEventDate(),
                event.getImageUrl(),
                calculateAverageRating(event)
        );
    }

    private EventDetailDto mapToDetailDto(Event event) {
        List<ArtistDto> artistDtos = event.getArtists().stream()
                .map(this::mapArtistToDto)
                .toList();

        List<RatingDto> ratingDtos = event.getRatings().stream()
                .map(this::mapRatingToDto)
                .sorted(Comparator.comparing(RatingDto::createdAt).reversed())
                .toList();

        return new EventDetailDto(
                event.getId(),
                event.getTitle(),
                event.getLocation(),
                event.getEventDate(),
                event.getImageUrl(),
                calculateAverageRating(event),
                artistDtos,
                ratingDtos
        );
    }

    private Double calculateAverageRating(Event event) {
        if (event.getRatings().isEmpty()) {
            return 0.0;
        }
        return event.getRatings().stream()
                .mapToInt(Rating::getStars)
                .average()                   // returns OptionalDouble
                .orElse(0.0);
    }

    private ArtistDto mapArtistToDto(Artist artist) {
        return new ArtistDto(
                artist.getId(),
                artist.getFirstName(),
                artist.getLastName(),
                artist.getDescription(),
                artist.getImageUrl()
        );
    }

    private RatingDto mapRatingToDto(Rating rating) {
        return new RatingDto(
                rating.getId(),
                rating.getStars(),
                rating.getComment(),
                rating.getCreatedAt()
        );
    }
}
