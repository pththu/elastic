package iuh.thu.elasticsearchdemo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import iuh.thu.elasticsearchdemo.enums.Genre;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.UuidGenerator;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "artists")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Artist {
    @Id
    @UuidGenerator(style = UuidGenerator.Style.RANDOM)
    @Column(name = "artist_id", columnDefinition = "UUID")
    UUID id;
    String name;
    @Enumerated(EnumType.STRING)
    Genre genre;

    @ManyToMany(mappedBy = "artists")
    List<Track> tracks;
    @ManyToMany(mappedBy = "artists")
    List<Album> albums;

    @Override
    public String toString() {
        return "Artist{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", genre=" + genre +
                '}';
    }
}
