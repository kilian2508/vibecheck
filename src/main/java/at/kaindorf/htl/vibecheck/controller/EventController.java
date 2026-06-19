package at.kaindorf.htl.vibecheck.controller;

import at.kaindorf.htl.vibecheck.dto.EventDetailDto;
import at.kaindorf.htl.vibecheck.dto.EventDto;
import at.kaindorf.htl.vibecheck.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    // @ParameterObject explodes the Pageable for Swagger-UI into:
    // - page (integer)
    // - size (integer)
    // - sort (array/string)
    @GetMapping
    public ResponseEntity<Page<EventDto>> getAllEvents(@PageableDefault(size = 12) @ParameterObject Pageable pageable) {
        Page<EventDto> eventPage = eventService.getAllEvents(pageable);
        return ResponseEntity.ok(eventPage);
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<EventDetailDto> getEventById(@PathVariable Long eventId) {
        return ResponseEntity.ok(eventService.getEventById(eventId));
    }

    @GetMapping("/artist/{artistId}")
    public ResponseEntity<List<EventDto>> getEventsByArtist(@PathVariable Long artistId) {
        return ResponseEntity.ok(eventService.getEventsByArtist(artistId));
    }
}
