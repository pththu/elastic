package iuh.thu.elasticsearchdemo.repository.elasticsearch;

import iuh.thu.elasticsearchdemo.model.document.TrackDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TrackSearchRepository extends ElasticsearchRepository<TrackDocument, UUID> {
}
