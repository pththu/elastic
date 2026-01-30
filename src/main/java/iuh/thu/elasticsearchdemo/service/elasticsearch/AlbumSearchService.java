package iuh.thu.elasticsearchdemo.service.elasticsearch;

import iuh.thu.elasticsearchdemo.dto.AlbumDto;
import iuh.thu.elasticsearchdemo.dto.ArtistDto;
import iuh.thu.elasticsearchdemo.mapper.AlbumMapper;
import iuh.thu.elasticsearchdemo.mapper.ArtistMapper;
import iuh.thu.elasticsearchdemo.model.document.AlbumDocument;
import iuh.thu.elasticsearchdemo.model.document.ArtistDocument;
import iuh.thu.elasticsearchdemo.repository.elasticsearch.AlbumSearchRepository;
import iuh.thu.elasticsearchdemo.repository.elasticsearch.ArtistSearchRepository;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@AllArgsConstructor
public class AlbumSearchService {
    AlbumSearchRepository albumSearchRepository;
    AlbumMapper albumMapper;

    public AlbumDocument save(AlbumDto dto) {
        if (dto == null) {
            return null;
        }
        return albumSearchRepository.save(albumMapper.dtoToDocument(dto));
    }
}
