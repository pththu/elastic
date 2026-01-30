package iuh.thu.elasticsearchdemo.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AlbumDto {
    UUID id;
    String title;
    int totalTrack;
    List<String> artists;
}
