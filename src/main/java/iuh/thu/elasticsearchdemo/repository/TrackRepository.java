package iuh.thu.elasticsearchdemo.repository;

import iuh.thu.elasticsearchdemo.dto.TrackDto;
import iuh.thu.elasticsearchdemo.enums.Genre;
import iuh.thu.elasticsearchdemo.model.Track;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TrackRepository extends JpaRepository<Track, UUID> {

    @Query("""
    SELECT DISTINCT t
    FROM Track t
    JOIN t.artists a
    WHERE (:title IS NULL OR LOWER(t.title) LIKE cast(CONCAT('%', :title, '%') As string ) )
      AND (:albumName IS NULL OR LOWER(t.album.title) LIKE cast(CONCAT('%', :albumName, '%') as string ) )
      AND (:genre IS NULL OR a.genre = :genre)
      AND (:artistsName IS NULL OR LOWER(a.name) IN :artistsName)
""")
    List<Track> searchTracks(
            @Param("title") String title,
            @Param("artistsName") List<String> artistsName,
            @Param("albumName") String albumName,
            @Param("genre") Genre genre
    );
};
