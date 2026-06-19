package at.kaindorf.htl.vibecheck.config;

import at.kaindorf.htl.vibecheck.entity.Artist;
import at.kaindorf.htl.vibecheck.entity.Event;
import at.kaindorf.htl.vibecheck.entity.Rating;
import at.kaindorf.htl.vibecheck.repository.ArtistRepository;
import at.kaindorf.htl.vibecheck.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Slf4j
class DataSeeder implements CommandLineRunner {

    private final ArtistRepository artistRepository;
    private final EventRepository eventRepository;
    private final ObjectMapper objectMapper;

    record ArtistDto(String firstName, String lastName, String description, String imageUrl) {
    }

    record EventDto(String title, String location, LocalDate eventDate, String imageUrl, List<String> artists,
                    List<RatingDto> ratings) {
    }

    record RatingDto(int stars, String comment, LocalDateTime createdAt) {
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        if (artistRepository.count() > 0 || eventRepository.count() > 0) {
            log.info("Database already seeded. Skipping...");
            return;
        }

        log.info("Seeding database...");

        // Seed Artists
        InputStream artistsStream = getClass().getResourceAsStream("/data/vibes_artists.json");
        ArtistDto[] artistDtoArray = objectMapper.readValue(artistsStream, ArtistDto[].class);

        Map<String, Artist> artistsMap = Arrays.stream(artistDtoArray)
                .map(dto -> {
                    Artist artist = new Artist();
                    artist.setFirstName(dto.firstName());
                    artist.setLastName(dto.lastName());
                    artist.setDescription(dto.description());
                    artist.setImageUrl(dto.imageUrl());
                    return artist;
                })
                .map(artistRepository::save)
                .collect(Collectors.toMap(
                        a -> a.getFirstName() + " " + a.getLastName(),
                        a -> a
                ));

        // Seed Events
        InputStream eventsStream = getClass().getResourceAsStream("/data/vibes_events.json");
        EventDto[] eventDtoArray = objectMapper.readValue(eventsStream, EventDto[].class);

        List<Event> events = Arrays.stream(eventDtoArray)
                .map(dto -> {
                    Event event = new Event(dto.title(), dto.location(), dto.eventDate(), dto.imageUrl());
                    
                    dto.artists().stream()
                            .map(artistsMap::get)
                            .filter(java.util.Objects::nonNull)
                            .forEach(event::addArtist);

                    dto.ratings().stream()
                            .map(rDto -> new Rating(rDto.stars(), rDto.comment(), rDto.createdAt()))
                            .forEach(event::addRating);

                    return event;
                })
                .toList();

        eventRepository.saveAll(events);

        log.info("Database seeding completed.");
    }
}
