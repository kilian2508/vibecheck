package at.kaindorf.htl.vibecheck.controller;

import at.kaindorf.htl.vibecheck.dto.RatingDto;
import at.kaindorf.htl.vibecheck.dto.RatingRequestDto;
import at.kaindorf.htl.vibecheck.service.RatingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ratings")
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;

    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<RatingDto>> getRatingsByEvent(@PathVariable Long eventId) {
        return ResponseEntity.ok(ratingService.getRatingsByEvent(eventId));
    }

    @PostMapping("/event/{eventId}")
    public ResponseEntity<RatingDto> addRating(@PathVariable Long eventId, @Valid @RequestBody RatingRequestDto ratingRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ratingService.addRating(eventId, ratingRequestDto));
    }
}
