package iuh.thu.elasticsearchdemo.repository.elasticsearch;

import iuh.thu.elasticsearchdemo.model.document.AlbumDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
    public interface AlbumSearchRepository extends ElasticsearchRepository<AlbumDocument, UUID> {
}
