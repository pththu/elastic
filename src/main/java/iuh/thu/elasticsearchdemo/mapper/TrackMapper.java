package iuh.thu.elasticsearchdemo.mapper;

import iuh.thu.elasticsearchdemo.dto.AlbumDto;
import iuh.thu.elasticsearchdemo.dto.ArtistDto;
import iuh.thu.elasticsearchdemo.model.Album;
import iuh.thu.elasticsearchdemo.model.Artist;
import iuh.thu.elasticsearchdemo.model.Track;
import iuh.thu.elasticsearchdemo.model.document.TrackDocument;
import iuh.thu.elasticsearchdemo.dto.TrackDto;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Component
public class TrackMapper {
    AlbumMapper albumMapper;
    ArtistMapper artistMapper;

    public TrackDto documentToDto(TrackDocument document) {
        if (document == null) {
            return null;
        }
        return TrackDto.builder()
                .id(document.getId())
                .title(document.getTitle())
                .build();
    }

    public TrackDocument dtoToDocument(TrackDto dto) {
        if (dto == null) {
            return null;
        }
        return TrackDocument.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .lyric(dto.getLyric())
                .albumName(dto.getAlbumDto().getTitle())
                .artists(dto.getArtistDtos()
                        .stream()
                        .map(a -> artistMapper.dtoToDocument(a))
                        .toList())
                .build();
    }

    public Track dtoToModel(TrackDto dto) {
        if (dto == null) {
            return null;
        }
        return Track.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .album(albumMapper.dtoToAlbum(dto.getAlbumDto()))
                .build();
    }

    public TrackDto modelToDto(Track track) {
        if (track == null) {
            return null;
        }
        List<ArtistDto> artistDtos = track.getArtists()
                .stream()
                .map(a -> artistMapper.artistToDto(a))
                .toList();
        return TrackDto.builder()
                .id(track.getId())
                .title(track.getTitle())
                .lyric(track.getLyric())
                .albumDto(albumMapper.albumToDto(track.getAlbum()))
                .artistDtos(artistDtos)
                .build();
    }
}
