package edu.spocinski.music_api.repos;


import edu.spocinski.music_api.entities.Artist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface ArtistRepository extends JpaRepository<Artist, Long> {




    List<Artist> findByNameContaining(String floorName);

    List<Artist> findByGenreContaining(String genreName);

    List<Artist> findByOriginLocationContaining(String location);

    Artist findByName(String name);
}
