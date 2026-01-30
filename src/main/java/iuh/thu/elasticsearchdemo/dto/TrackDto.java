package iuh.thu.elasticsearchdemo.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TrackDto {
    UUID id;
    String title;
    String lyric;
    AlbumDto albumDto;
    List<ArtistDto> artistDtos;
}
