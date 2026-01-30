package iuh.thu.elasticsearchdemo.model.document;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(indexName = "tracks")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TrackDocument {
    @Id
    UUID id;
    @Field(type = FieldType.Text)
    String title;
    @Field(type = FieldType.Text)
    String lyric;
    @Field(type = FieldType.Nested)
    List<ArtistDocument> artists;
    @Field(type = FieldType.Text)
    String albumName;
}
