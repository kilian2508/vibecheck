package at.kaindorf.htl.vibecheck.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RatingRequestDto(
    @NotNull @Min(1) @Max(5) Integer stars,
    @NotBlank String comment
) {}
