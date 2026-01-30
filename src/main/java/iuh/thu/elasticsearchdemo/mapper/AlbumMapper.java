package iuh.thu.elasticsearchdemo.mapper;

import iuh.thu.elasticsearchdemo.dto.AlbumDto;
import iuh.thu.elasticsearchdemo.model.Album;
import iuh.thu.elasticsearchdemo.model.document.AlbumDocument;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component
public class AlbumMapper {
    public AlbumDto albumToDto(Album album) {
        if (album == null) {
            return null;
        }
        return AlbumDto.builder()
                .id(album.getId())
                .title(album.getTitle())
                .totalTrack(album.getTotalTrack())
                .build();
    }

    public AlbumDocument albumToDocument(Album album) {
        if (album == null) {
            return null;
        }
        return AlbumDocument.builder()
                .id(album.getId())
                .title(album.getTitle())
                .totalTrack(album.getTotalTrack())
                .build();
    }

    public Album dtoToAlbum(AlbumDto dto) {
        if (dto == null) {
            return null;
        }
        return Album.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .totalTrack(dto.getTotalTrack())
                .build();
    }

    public AlbumDocument dtoToDocument(AlbumDto dto) {
        if (dto == null) {
            return null;
        }
        return AlbumDocument.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .totalTrack(dto.getTotalTrack())
                .build();
    }
}
