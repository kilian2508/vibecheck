package at.kaindorf.htl.vibecheck.repository;

import at.kaindorf.htl.vibecheck.entity.Artist;
import at.kaindorf.htl.vibecheck.entity.Event;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Testcontainers
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class EventRepositoryTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:16")
            .withDatabaseName("vibecheckdb")
            .withUsername("postgres")
            .withPassword("geheim123");

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private ArtistRepository artistRepository;

    @Test
    void test() {
        assertThat(postgres.isRunning()).isTrue();
    }

    @Test
    void shouldFindEventsByArtistId() {
        // Given
        Artist artist = new Artist();
        artist.setFirstName("John");
        artist.setLastName("Doe");
        artist = artistRepository.save(artist);

        Event event1 = new Event("Concert A", "Location A", LocalDate.now(), "url1");
        event1.addArtist(artist);
        eventRepository.save(event1);

        Event event2 = new Event("Concert B", "Location B", LocalDate.now().plusDays(1), "url2");
        eventRepository.save(event2);

        // When
        List<Event> foundEvents = eventRepository.findByArtists_Id(artist.getId());

        // Then
        assertThat(foundEvents).hasSize(1);
        assertThat(foundEvents.getFirst().getTitle()).isEqualTo("Concert A");
    }
}
