package iuh.thu.elasticsearchdemo.mapper;

import iuh.thu.elasticsearchdemo.dto.ArtistDto;
import iuh.thu.elasticsearchdemo.enums.Genre;
import iuh.thu.elasticsearchdemo.model.Artist;
import iuh.thu.elasticsearchdemo.model.document.ArtistDocument;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@AllArgsConstructor
@Component
public class ArtistMapper {
    public ArtistDto artistToDto(Artist artist) {
        if (artist == null) {
            return null;
        }

        return ArtistDto.builder()
                .id(artist.getId())
                .name(artist.getName())
                .genre(artist.getGenre())
                .build();
    }

    public Artist dtoToArtist(ArtistDto artistDto) {
        if (artistDto == null) {
            return null;
        }

        return Artist.builder()
                .id(artistDto.getId())
                .name(artistDto.getName())
                .genre(artistDto.getGenre())
                .build();
    }

    public ArtistDocument dtoToDocument(ArtistDto dto) {
        if (dto == null) {
            return null;
        }

        return ArtistDocument.builder()
                .id(dto.getId())
                .name(dto.getName())
                .genre(dto.getGenre())
                .build();
    }
}
