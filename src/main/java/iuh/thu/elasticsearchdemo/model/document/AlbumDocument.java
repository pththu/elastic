package iuh.thu.elasticsearchdemo.model.document;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(indexName = "albums")
public class AlbumDocument {
    @Id
    @Field(type = FieldType.Keyword)
    UUID id;
    @Field(type = FieldType.Text)
    String title;
    @Field(type = FieldType.Integer)
    int totalTrack;
    @MultiField(mainField = @Field(
            type = FieldType.Text, fielddata = true),
            otherFields = {@InnerField(suffix = "keyword", type = FieldType.Keyword)}
    )
    List<String> artistName;
}
