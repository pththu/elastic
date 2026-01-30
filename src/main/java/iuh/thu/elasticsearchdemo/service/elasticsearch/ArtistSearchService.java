package iuh.thu.elasticsearchdemo.service.elasticsearch;

import iuh.thu.elasticsearchdemo.dto.ArtistDto;
import iuh.thu.elasticsearchdemo.mapper.ArtistMapper;
import iuh.thu.elasticsearchdemo.model.document.ArtistDocument;
import iuh.thu.elasticsearchdemo.repository.elasticsearch.ArtistSearchRepository;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@AllArgsConstructor
public class ArtistSearchService {
    ArtistSearchRepository artistSearchRepository;
    ArtistMapper artistMapper;

    public ArtistDocument save(ArtistDto dto) {
        if (dto == null) {
            return null;
        }
        return artistSearchRepository.save(artistMapper.dtoToDocument(dto));
    }
}
