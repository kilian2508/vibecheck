package at.kaindorf.htl.vibecheck.dto;

import java.time.LocalDate;

public record EventDto(
    Long id,
    String title,
    String location,
    LocalDate eventDate,
    String imageUrl,
    Double averageRating
) {}
