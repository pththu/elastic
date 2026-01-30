package iuh.thu.elasticsearchdemo.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.UuidGenerator;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tracks")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Track {
    @Id
    @UuidGenerator(style = UuidGenerator.Style.RANDOM)
    @Column(name = "track_id", columnDefinition = "UUID")
    UUID id;
    String title;
    @Column(columnDefinition = "TEXT")
    String lyric;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "album_id", columnDefinition = "UUID")
    Album album;

    @ManyToMany
    @JoinTable(
            name = "track_artist",
            joinColumns = @JoinColumn(name = "track_id"),
            inverseJoinColumns = @JoinColumn(name = "artist_id")
    )
    List<Artist> artists;
}
