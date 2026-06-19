package at.kaindorf.htl.vibecheck.controller;

import at.kaindorf.htl.vibecheck.dto.RatingDto;
import at.kaindorf.htl.vibecheck.dto.RatingRequestDto;
import at.kaindorf.htl.vibecheck.service.RatingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(RatingController.class)
class RatingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private RatingService ratingService;

    @Test
    void shouldReturnRatingsForEvent() throws Exception {
        // Given
        RatingDto ratingDto = new RatingDto(1L, 5, "Great event!", LocalDateTime.now());
        when(ratingService.getRatingsByEvent(1L)).thenReturn(List.of(ratingDto));

        // When & Then
        mockMvc.perform(get("/api/v1/ratings/event/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].stars").value(5))
                .andExpect(jsonPath("$[0].comment").value("Great event!"));
    }

    @Test
    void shouldAddRating() throws Exception {
        // Given
        RatingRequestDto requestDto = new RatingRequestDto(4, "Nice!");
        RatingDto responseDto = new RatingDto(1L, 4, "Nice!", LocalDateTime.now());
        when(ratingService.addRating(eq(1L), any(RatingRequestDto.class))).thenReturn(responseDto);

        // When & Then
        mockMvc.perform(post("/api/v1/ratings/event/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.stars").value(4))
                .andExpect(jsonPath("$.comment").value("Nice!"));
    }

    @Test
    void shouldReturnBadRequestWhenValidationFails() throws Exception {
        // Given
        RatingRequestDto invalidRequest = new RatingRequestDto(6, ""); // Invalid stars (>5) and empty comment

        // When & Then
        mockMvc.perform(post("/api/v1/ratings/event/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest());
    }
}
