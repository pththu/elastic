package iuh.thu.elasticsearchdemo.dto;

import iuh.thu.elasticsearchdemo.enums.Genre;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ArtistDto {
    UUID id;
    String name;
    Genre genre;
}
