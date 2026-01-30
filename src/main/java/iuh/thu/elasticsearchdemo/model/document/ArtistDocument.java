package iuh.thu.elasticsearchdemo.model.document;

import iuh.thu.elasticsearchdemo.enums.Genre;
import lombok.*;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(indexName = "artists")
public class ArtistDocument {
    @Field(type = FieldType.Keyword)
    UUID id;
    @Field(type = FieldType.Text)
    String name;
    @Field(type = FieldType.Keyword)
    Genre genre;
}
