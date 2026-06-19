package at.kaindorf.htl.vibecheck.service;

import at.kaindorf.htl.vibecheck.dto.ArtistDto;
import at.kaindorf.htl.vibecheck.entity.Artist;
import at.kaindorf.htl.vibecheck.exception.ResourceNotFoundException;
import at.kaindorf.htl.vibecheck.repository.ArtistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtistService {

    /*
    Aufgabe der Service Klasse:
    - Mapping von Entity Objekten auf DTO records
    - Umsetzung von Business Logic um den RestController schlank zu halten
     */

    private final ArtistRepository artistRepository;

    @Transactional(readOnly = true)
    public List<ArtistDto> getAllArtists() {
        return artistRepository.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public ArtistDto getArtistById(Long id) {
        return artistRepository.findById(id)
                .map(this::mapToDto)
                .orElseThrow(() -> new ResourceNotFoundException("Artist not found with id " + id));
    }

    private ArtistDto mapToDto(Artist artist) {
        return new ArtistDto(
                artist.getId(),
                artist.getFirstName(),
                artist.getLastName(),
                artist.getDescription(),
                artist.getImageUrl()
        );
    }
}
