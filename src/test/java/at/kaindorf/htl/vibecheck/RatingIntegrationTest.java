package at.kaindorf.htl.vibecheck;

import at.kaindorf.htl.vibecheck.dto.RatingRequestDto;
import at.kaindorf.htl.vibecheck.entity.Event;
import at.kaindorf.htl.vibecheck.repository.EventRepository;
import at.kaindorf.htl.vibecheck.repository.RatingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@Testcontainers
@org.springframework.test.context.TestPropertySource(properties = "spring.mvc.pathmatch.matching-strategy=ant_path_matcher")
class RatingIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16");

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private RatingRepository ratingRepository;

    @BeforeEach
    void setUp() {
        ratingRepository.deleteAll();
        eventRepository.deleteAll();
    }

    @Test
    void shouldAddRatingAndRetrieveIt() throws Exception {
        // Given
        Event event = new Event("Test Event", "Vienna", LocalDate.now(), "url");
        event = eventRepository.save(event);

        RatingRequestDto request = new RatingRequestDto(5, "Amazing!");

        // When: Add Rating
        mockMvc.perform(post("/api/v1/ratings/event/" + event.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.stars").value(5))
                .andExpect(jsonPath("$.comment").value("Amazing!"));

        // Then: Retrieve Ratings for Event
        mockMvc.perform(get("/api/v1/ratings/event/" + event.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].stars").value(5))
                .andExpect(jsonPath("$[0].comment").value("Amazing!"));
    }
}
