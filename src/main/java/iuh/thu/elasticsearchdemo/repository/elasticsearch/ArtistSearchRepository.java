package iuh.thu.elasticsearchdemo.repository.elasticsearch;

import iuh.thu.elasticsearchdemo.model.Artist;
import iuh.thu.elasticsearchdemo.model.document.ArtistDocument;
import lombok.AllArgsConstructor;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ArtistSearchRepository extends ElasticsearchRepository<ArtistDocument, UUID> {
}
