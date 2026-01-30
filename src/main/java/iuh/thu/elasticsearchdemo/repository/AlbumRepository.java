package iuh.thu.elasticsearchdemo.repository;

import iuh.thu.elasticsearchdemo.model.Album;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AlbumRepository extends JpaRepository<Album, UUID> {
    UUID id(UUID id);
}
