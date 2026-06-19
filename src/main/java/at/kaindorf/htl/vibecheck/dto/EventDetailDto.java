package at.kaindorf.htl.vibecheck.dto;

import java.time.LocalDate;
import java.util.List;

public record EventDetailDto(
    Long id,
    String title,
    String location,
    LocalDate eventDate,
    String imageUrl,
    Double averageRating,
    List<ArtistDto> artists,
    List<RatingDto> ratings
) {}
