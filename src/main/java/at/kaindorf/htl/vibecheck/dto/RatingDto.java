package at.kaindorf.htl.vibecheck.dto;

import java.time.LocalDateTime;

public record RatingDto(
    Long id,
    int stars,
    String comment,
    LocalDateTime createdAt
) {}
