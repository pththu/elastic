package iuh.thu.elasticsearchdemo.service.elasticsearch;

import co.elastic.clients.elasticsearch._types.query_dsl.QueryBuilders;
import iuh.thu.elasticsearchdemo.dto.TrackDto;
import iuh.thu.elasticsearchdemo.enums.Genre;
import iuh.thu.elasticsearchdemo.mapper.TrackMapper;
import iuh.thu.elasticsearchdemo.model.document.TrackDocument;
import iuh.thu.elasticsearchdemo.repository.elasticsearch.TrackSearchRepository;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.Criteria;
import org.springframework.data.elasticsearch.core.query.CriteriaQuery;
import org.springframework.data.elasticsearch.core.query.Query;
import org.springframework.data.elasticsearch.core.query.StringQuery;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.StreamSupport;

@Service
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@AllArgsConstructor
public class TrackSearchService {
    TrackSearchRepository trackRepository;
    TrackMapper trackMapper;
    ElasticsearchOperations operations;

    public TrackDocument save(TrackDto dto) {
        if (dto == null) {
            return null;
        }
        return trackRepository.save(trackMapper.dtoToDocument(dto));
    }

    public List<TrackDocument> getAll() {
        return StreamSupport.stream(trackRepository.findAll().spliterator(), false).toList();
    }

    public List<UUID> searchByCriteria(String title, List<String> artistsName, Genre genre, String albumName) {
        Criteria criteria = new Criteria();
        List<Criteria> mustCriteria = new ArrayList<>();

        // Title condition
        if (title != null && !title.trim().isEmpty()) {
            mustCriteria.add(new Criteria("title").expression("*" + title.toLowerCase() + "*"));
        }

        // Album name condition
        if (albumName != null && !albumName.trim().isEmpty()) {
            mustCriteria.add(new Criteria("albumName").matches(albumName.toLowerCase()));
        }

        // Nested artists condition
        if (genre != null || (artistsName != null && !artistsName.isEmpty())) {
            Criteria artistsCriteria = new Criteria("artists");

            if (genre != null && (artistsName != null && !artistsName.isEmpty())) {
                // Both genre AND artistsName
                Criteria genreCriteria = new Criteria("artists.genre").is(genre.toString());

                // Create OR condition for artist names
                Criteria artistNameCriteria = new Criteria();
                for (int i = 0; i < artistsName.size(); i++) {
                    if (i == 0) {
                        artistNameCriteria = new Criteria("artists.name").matches(artistsName.get(i));
                    } else {
                        artistNameCriteria = artistNameCriteria.or("artists.name").matches(artistsName.get(i));
                    }
                }

                artistsCriteria = artistsCriteria.subCriteria(
                        genreCriteria.and(artistNameCriteria)
                );
            } else if (genre != null) {
                // Only genre
                artistsCriteria = artistsCriteria.subCriteria(
                        new Criteria("artists.genre").is(genre.toString())
                );
            } else {
                // Only artistsName
                Criteria artistNameCriteria = new Criteria();
                for (int i = 0; i < artistsName.size(); i++) {
                    if (i == 0) {
                        artistNameCriteria = new Criteria("artists.name").matches(artistsName.get(i));
                    } else {
                        artistNameCriteria = artistNameCriteria.or("artists.name").matches(artistsName.get(i));
                    }
                }
                artistsCriteria = artistsCriteria.subCriteria(artistNameCriteria);
            }

            mustCriteria.add(artistsCriteria);
        }

        // Combine all criteria with AND
        if (!mustCriteria.isEmpty()) {
            criteria = mustCriteria.get(0);
            for (int i = 1; i < mustCriteria.size(); i++) {
                criteria = criteria.and(mustCriteria.get(i));
            }
        }

        Query query = new CriteriaQuery(criteria);

        SearchHits<TrackDocument> searchHits = operations.search(query, TrackDocument.class);

        System.out.println(searchHits);

        List<TrackDocument> trackDocuments = searchHits.stream()
                .map(SearchHit::getContent)
                .toList();

        System.out.println("Size: " + trackDocuments.size());

        return trackDocuments.stream()
                .map(TrackDocument::getId)
                .toList();
    }

    public List<UUID> searchByString(String title, List<String> artistsName, Genre genre, String albumName) {
        List<String> mustConditions = new ArrayList<>();

        // Title condition
        if (title != null && !title.trim().isEmpty()) {
            mustConditions.add(String.format(
                    "{ \"wildcard\": { \"title\": { \"value\": \"*%s*\", \"case_insensitive\": true } } }",
                    title.toLowerCase()
            ));
        }

        // Album name condition - sử dụng wildcard thay vì match
        if (albumName != null && !albumName.trim().isEmpty()) {
            mustConditions.add(String.format(
                    "{ \"match\": { \"albumName\": { \"query\": \"%s\"} } }",
                    albumName.toLowerCase()
            ));
        }

        // Nested artists condition
        if (genre != null || (artistsName != null && !artistsName.isEmpty())) {
            List<String> nestedMust = new ArrayList<>();

            // Genre
            if (genre != null) {
                nestedMust.add(String.format(
                        "{ \"term\": { \"artists.genre\": \"%s\" } }",
                        genre.toString()
                ));
            }

            // Artist names (OR)
            if (artistsName != null && !artistsName.isEmpty()) {
                List<String> artistShould = new ArrayList<>();
                for (String name : artistsName) {
                    artistShould.add(String.format(
                            "{ \"wildcard\": { \"artists.name\": { \"value\": \"*%s*\", \"case_insensitive\": true } } }",
                            name.toLowerCase()
                    ));
                }

                String artistBoolQuery = String.format(
                        "{ \"bool\": { \"should\": [ %s ], \"minimum_should_match\": 1 } }",
                        String.join(", ", artistShould)
                );
                nestedMust.add(artistBoolQuery);
            }

            String nestedQuery = String.format(
                    "{ \"nested\": { " +
                            "\"path\": \"artists\", " +
                            "\"query\": { " +
                            "\"bool\": { " +
                            "\"should\": [ %s ] } } } }",
                    String.join(", ", nestedMust)
            );

            mustConditions.add(nestedQuery);
        }

        String jsonQuery = String.format(
                "{ \"bool\": { \"should\": [ %s ] } }",
                String.join(", ", mustConditions)
        );

        System.out.println("Elasticsearch Query: " + jsonQuery);

        Query query = new StringQuery(jsonQuery);

        SearchHits<TrackDocument> searchHits = operations.search(query, TrackDocument.class);
        List<TrackDocument> trackDocuments = searchHits.stream()
                .map(SearchHit::getContent)
                .toList();

        System.out.println("Size: " + trackDocuments.size());

        return trackDocuments.stream()
                .map(TrackDocument::getId)
                .toList();
    }

    public List<UUID> searchByNative(String title, List<String> artistsName, Genre genre, String albumName) {
        Query query = NativeQuery.builder()
                .withQuery(q -> q
                        .bool(b -> {
                            // Title condition
                            if (title != null && !title.trim().isEmpty()) {
                                String finalTitle = title.toLowerCase();
                                b.must(m -> m
                                        .wildcard(w -> w
                                                .field("title")
                                                .value("*" + finalTitle + "*")
                                                .caseInsensitive(true)
                                        )
                                );
                            }

                            // Album name condition - sử dụng wildcard thay vì match
                            if (albumName != null && !albumName.trim().isEmpty()) {
                                String finalAlbumName = albumName.toLowerCase();
                                b.should(m -> m
                                        .wildcard(w -> w
                                                .field("albumName")
                                                .value("*" + finalAlbumName + "*")
                                                .caseInsensitive(true)
                                        )
                                );
                            }

                            // Nested artists condition
                            if (genre != null || (artistsName != null && !artistsName.isEmpty())) {
                                b.should(m -> m
                                        .nested(n -> n
                                                .path("artists")
                                                .query(nq -> nq
                                                        .bool(nb -> {
                                                            // Genre - giữ nguyên term query
                                                            if (genre != null) {
                                                                Genre finalGenre = genre;
                                                                nb.should(gm -> gm
                                                                        .term(t -> t
                                                                                .field("artists.genre")
                                                                                .value(finalGenre.toString())
                                                                        )
                                                                );
                                                            }

                                                            // Artist names (OR) - sử dụng wildcard thay vì match
                                                            if (artistsName != null && !artistsName.isEmpty()) {
                                                                nb.should(am -> am
                                                                        .bool(ab -> {
                                                                            for (String name : artistsName) {
                                                                                String finalName = name.toLowerCase();
                                                                                ab.should(s -> s
                                                                                        .wildcard(w -> w
                                                                                                .field("artists.name")
                                                                                                .value("*" + finalName + "*")
                                                                                                .caseInsensitive(true)
                                                                                        )
                                                                                );
                                                                            }
                                                                            return ab.minimumShouldMatch("1");
                                                                        })
                                                                );
                                                            }

                                                            return nb;
                                                        })
                                                )
                                        )
                                );
                            }

                            return b;
                        })
                )
                .build();

        SearchHits<TrackDocument> searchHits = operations.search(query, TrackDocument.class);

        List<TrackDocument> trackDocuments = searchHits
                .stream()
                .map(SearchHit::getContent)
                .toList();

        System.out.println("Size: " + trackDocuments.size());

        return trackDocuments.stream()
                .map(TrackDocument::getId)
                .toList();
    }
}
