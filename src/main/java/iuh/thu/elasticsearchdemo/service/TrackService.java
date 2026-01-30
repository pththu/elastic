package iuh.thu.elasticsearchdemo.service;

import iuh.thu.elasticsearchdemo.dto.TrackDto;
import iuh.thu.elasticsearchdemo.enums.Genre;
import iuh.thu.elasticsearchdemo.model.Track;
import iuh.thu.elasticsearchdemo.repository.TrackRepository;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@AllArgsConstructor
public class TrackService {
    TrackRepository trackRepository;

    public List<Track> getAll() {
        return trackRepository.findAll();
    }

    public List<Track> findAllById (List<UUID> Ids) {
        return trackRepository.findAllById(Ids);
    }

    public Track save(Track track) {
        if (track == null) {
            return null;
        }
        return trackRepository.save(track);
    }

    public List<Track> searchTracks(String title, List<String> artistsName, String albumName, Genre genre) {
        return trackRepository.searchTracks(title, artistsName, albumName, genre);
    }
}
