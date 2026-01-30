package iuh.thu.elasticsearchdemo.controller;

import iuh.thu.elasticsearchdemo.dto.AlbumDto;
import iuh.thu.elasticsearchdemo.dto.ArtistDto;
import iuh.thu.elasticsearchdemo.dto.TrackDto;
import iuh.thu.elasticsearchdemo.enums.Genre;
import iuh.thu.elasticsearchdemo.mapper.AlbumMapper;
import iuh.thu.elasticsearchdemo.mapper.ArtistMapper;
import iuh.thu.elasticsearchdemo.mapper.TrackMapper;
import iuh.thu.elasticsearchdemo.model.Album;
import iuh.thu.elasticsearchdemo.model.Artist;
import iuh.thu.elasticsearchdemo.model.Track;
import iuh.thu.elasticsearchdemo.model.document.TrackDocument;
import iuh.thu.elasticsearchdemo.service.AlbumService;
import iuh.thu.elasticsearchdemo.service.ArtistService;
import iuh.thu.elasticsearchdemo.service.TrackService;
import iuh.thu.elasticsearchdemo.service.elasticsearch.AlbumSearchService;
import iuh.thu.elasticsearchdemo.service.elasticsearch.ArtistSearchService;
import iuh.thu.elasticsearchdemo.service.elasticsearch.TrackSearchService;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tracks")
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@AllArgsConstructor
public class TrackController {
    TrackSearchService trackSearchService;
    ArtistSearchService artistSearchService;
    AlbumSearchService albumSearchService;

    TrackService trackService;
    ArtistService artistService;
    AlbumService albumService;

    TrackMapper trackMapper;
    ArtistMapper artistMapper;
    AlbumMapper albumMapper;

    @PostMapping("/search-tracks")
    public ResponseEntity<Map<String, Object>> searchTracks(@RequestBody Map<String, Object> searchBody) {
        Map<String, Object> response = new HashMap<>();

        String title = searchBody.get("title") != null ? ((String) searchBody.get("title")).trim().toLowerCase() : null;
        String albumName = searchBody.get("albumName") != null ? ((String) searchBody.get("albumName")).trim().toLowerCase() : null;
        Genre genre = searchBody.get("genre") != null ? Genre.valueOf(((String) searchBody.get("genre")).toUpperCase().trim()) : null;

        List<String> artistsName = null;

        if (searchBody.get("artistsName") instanceof List<?> list && !list.isEmpty()) {
            artistsName = list.stream()
                    .map(Object::toString)
                    .map(String::toLowerCase)
                    .toList();
        }
        if (title == null && albumName == null && genre == null && artistsName.size() == 0) {
            response.put("message", "Query empty");
            return ResponseEntity.ok(response);
        }

        List<Track> tracks = trackService.searchTracks(title, artistsName, albumName, genre);
        List<TrackDto> trackDtos = tracks.stream().map(t -> trackMapper.modelToDto(t)).toList();

        if (tracks.size() == 0) {
            response.put("message", "Data not found");
        } else {
            response.put("message", "Success");
            response.put("data", trackDtos);
        }

        return ResponseEntity.ok(response);
    }

    @PostMapping("/elastic-search-tracks")
    public ResponseEntity<Map<String, Object>> elasticSearchTracks(@RequestBody Map<String, Object> searchBody) {
        Map<String, Object> response = new HashMap<>();

        String title = searchBody.get("title") != null ? ((String) searchBody.get("title")).trim().toLowerCase() : null;
        String albumName = searchBody.get("albumName") != null ? ((String) searchBody.get("albumName")).trim().toLowerCase() : null;
        Genre genre = searchBody.get("genre") != null ? Genre.valueOf(((String) searchBody.get("genre")).toUpperCase().trim()) : null;

        List<String> artistsName = null;

        if (searchBody.get("artistsName") instanceof List<?> list && !list.isEmpty()) {
            artistsName = list.stream()
                    .map(Object::toString)
                    .map(String::toLowerCase)
                    .toList();
        }
        if (title == null && albumName == null && genre == null && artistsName.size() == 0) {
            response.put("message", "Query empty");
            return ResponseEntity.ok(response);
        }
        List<UUID> trackIds = trackSearchService.searchByCriteria(title, artistsName, genre, albumName);

        if (trackIds.size() == 0) {
            response.put("message", "Data not found");
        } else {
            List<TrackDto> trackDtos = trackService.findAllById(trackIds)
                    .stream()
                    .map(t -> trackMapper.modelToDto(t))
                    .toList();
            response.put("message", "Success");
            response.put("data", trackDtos);
        }

        return ResponseEntity.ok(response);
    }

    @PostMapping("/elastic-search-string")
    public ResponseEntity<Map<String, Object>> elasticSearchStringTracks(@RequestBody Map<String, Object> searchBody) {
        Map<String, Object> response = new HashMap<>();

        String title = searchBody.get("title") != null ? ((String) searchBody.get("title")).trim().toLowerCase() : null;
        String albumName = searchBody.get("albumName") != null ? ((String) searchBody.get("albumName")).trim().toLowerCase() : null;
        Genre genre = searchBody.get("genre") != null ? Genre.valueOf(((String) searchBody.get("genre")).toUpperCase().trim()) : null;

        List<String> artistsName = null;

        if (searchBody.get("artistsName") instanceof List<?> list && !list.isEmpty()) {
            artistsName = list.stream()
                    .map(Object::toString)
                    .map(String::toLowerCase)
                    .toList();
        }
        if (title == null && albumName == null && genre == null && artistsName.size() == 0) {
            response.put("message", "Query empty");
            return ResponseEntity.ok(response);
        }
        List<UUID> trackIds = trackSearchService.searchByString(title, artistsName, genre, albumName);

        if (trackIds.size() == 0) {
            response.put("message", "Data not found");
        } else {
            List<TrackDto> trackDtos = trackService.findAllById(trackIds)
                    .stream()
                    .map(t -> trackMapper.modelToDto(t))
                    .toList();
            response.put("message", "Success");
            response.put("data", trackDtos);
        }

        return ResponseEntity.ok(response);
    }

    @PostMapping("/elastic-search-native")
    public ResponseEntity<Map<String, Object>> elasticSearchNativeTracks(@RequestBody Map<String, Object> searchBody) {
        Map<String, Object> response = new HashMap<>();

        String title = searchBody.get("title") != null ? ((String) searchBody.get("title")).trim().toLowerCase() : null;
        String albumName = searchBody.get("albumName") != null ? ((String) searchBody.get("albumName")).trim().toLowerCase() : null;
        Genre genre = searchBody.get("genre") != null ? Genre.valueOf(((String) searchBody.get("genre")).toUpperCase().trim()) : null;

        List<String> artistsName = null;

        if (searchBody.get("artistsName") instanceof List<?> list && !list.isEmpty()) {
            artistsName = list.stream()
                    .map(Object::toString)
                    .map(String::toLowerCase)
                    .toList();
        }
        if (title == null && albumName == null && genre == null && artistsName.size() == 0) {
            response.put("message", "Query empty");
            return ResponseEntity.ok(response);
        }
        List<UUID> trackIds = trackSearchService.searchByNative(title, artistsName, genre, albumName);

        if (trackIds.size() == 0) {
            response.put("message", "Data not found");
        } else {
            List<TrackDto> trackDtos = trackService.findAllById(trackIds)
                    .stream()
                    .map(t -> trackMapper.modelToDto(t))
                    .toList();
            response.put("message", "Success");
            response.put("data", trackDtos);
        }

        return ResponseEntity.ok(response);
    }


    @PostMapping("/add-track")
    public ResponseEntity<Map<String, Object>> saveTrack(@RequestBody Map<String, Object> trackBody) {
        Map<String, Object> response = new HashMap<>();

        if (trackBody == null) {
            return null;
        }

        String title = ((String) trackBody.get("title")).trim();
        String lyric = ((String) trackBody.get("lyric")).trim();
        UUID albumId = UUID.fromString(((String) trackBody.get("albumId")).trim());
        List<UUID> aritstIds = ((List<String>) trackBody.get("artistIds"))
                .stream()
                .map(UUID::fromString)
                .toList();

        System.out.println("ID" + aritstIds + aritstIds.getClass());
        Album album = albumService.findById(albumId);
        List<Artist> artists = artistService.findAllById(aritstIds);

        Track newTrack = Track.builder()
                .title(title)
                .lyric(lyric)
                .album(album)
                .artists(artists)
                .build();

        newTrack = trackService.save(newTrack);
        if (newTrack == null) {
            response.put("message", "Save failure");
        } else {
            // update total tracks
            album.setTotalTrack(album.getTotalTrack() + 1);
            albumService.save(album);

            TrackDto trackDto = trackMapper.modelToDto(newTrack);
            trackSearchService.save(trackDto);
            response.put("message", "Save success");
            response.put("data", trackDto);
        }

        return ResponseEntity.ok(response);
    }

    @PostMapping("/add-artist")
    public ResponseEntity<Map<String, Object>> saveArtist(@RequestBody ArtistDto artistDto) {
        Map<String, Object> response = new HashMap<>();
        if (artistDto == null) {
            response.put("message", "Data empty");
        }

        Artist newArtist = artistService.save(artistMapper.dtoToArtist(artistDto));
        if (newArtist.getId() == null) {
            response.put("message", "Save failure");
        } else {
            artistDto.setId(newArtist.getId());
            artistSearchService.save(artistDto);
            response.put("message", "Save success");
            response.put("data", artistDto);
        }

        return ResponseEntity.ok(response);
    }

    @PostMapping("/add-album")
    public ResponseEntity<Map<String, Object>> saveAlbum(@RequestBody Map<String, Object> albumBody) {
        Map<String, Object> response = new HashMap<>();
        if (albumBody == null) {
            response.put("message", "Data empty");
        }

        String title = ((String) albumBody.get("title")).trim();
        int totalTrack = ((Integer) albumBody.get("totalTrack")).intValue();
        List<UUID> aritstIds = ((List<String>) albumBody.get("artistIds"))
                .stream()
                .map(UUID::fromString)
                .toList();

        List<Artist> artists = artistService.findAllById(aritstIds);

        Album newAlbum = Album.builder()
                .title(title)
                .totalTrack(totalTrack)
                .artists(artists)
                .build();
        newAlbum = albumService.save(newAlbum);
        if (newAlbum.getId() == null) {
            response.put("message", "Save failure");
        } else {
            AlbumDto albumDto = AlbumDto.builder()
                    .id(newAlbum.getId())
                    .title(newAlbum.getTitle())
                    .totalTrack(newAlbum.getTotalTrack())
                    .artists(newAlbum.getArtists()
                            .stream()
                            .map(a -> a.getName())
                            .toList())
                    .build();
            albumSearchService.save(albumDto);

            response.put("message", "Save success");
            response.put("data", albumDto);
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping()
    public ResponseEntity<Map<String, Object>> getAllTrack() {
        Map<String, Object> response = new HashMap<>();

        List<TrackDto> trackDtos = trackService.getAll()
                .stream()
                .map(t -> trackMapper.modelToDto(t))
                .toList();

        if (trackDtos.size() == 0) {
            response.put("message", "Data empty");
        } else {
            response.put("message", "Success");
            response.put("data", trackDtos);
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/elastic")
    public ResponseEntity<Map<String, Object>> getAllTrackOfElastic() {
        Map<String, Object> response = new HashMap<>();

        List<TrackDocument> trackDocuments = trackSearchService.getAll();

        if (trackDocuments.size() == 0) {
            response.put("message", "Data empty");
        } else {
            response.put("message", "Success");
            response.put("data", trackDocuments);
        }
        return ResponseEntity.ok(response);
    }

}
