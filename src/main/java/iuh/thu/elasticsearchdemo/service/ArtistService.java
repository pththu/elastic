package iuh.thu.elasticsearchdemo.service;

import iuh.thu.elasticsearchdemo.model.Album;
import iuh.thu.elasticsearchdemo.model.Artist;
import iuh.thu.elasticsearchdemo.repository.ArtistRepository;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@AllArgsConstructor
public class ArtistService {
    ArtistRepository artistRepository;

    public Artist save(Artist artist) {
        if (artist == null) {
            return null;
        }
        return artistRepository.save(artist);
    }

    public Artist findById(UUID id) {
        return artistRepository.findById(id).orElse(null);
    }

    public List<Artist> findAllById(List<UUID> listIds) {
        return artistRepository.findAllById(listIds);
    }
}

