package iuh.thu.elasticsearchdemo.service;

import iuh.thu.elasticsearchdemo.model.Album;
import iuh.thu.elasticsearchdemo.repository.AlbumRepository;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@AllArgsConstructor
public class AlbumService {
    AlbumRepository albumRepository;

    public Album save(Album album) {
        if (album == null) {
            return null;
        }
        return albumRepository.save(album);
    }

    public Album findById(UUID id) {
        return albumRepository.findById(id).orElse(null);
    }

    public List<Album> findAllById(List<UUID> listIds) {
        return albumRepository.findAllById(listIds);
    }
}
