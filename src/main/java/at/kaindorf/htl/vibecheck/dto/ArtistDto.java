package at.kaindorf.htl.vibecheck.dto;

public record ArtistDto(
    Long id,
    String firstName,
    String lastName,
    String description,
    String imageUrl
) {}
