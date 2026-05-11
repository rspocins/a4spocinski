package edu.spocinski.music_api.repos;

import edu.spocinski.music_api.DTOs.AlbumDTO;
import edu.spocinski.music_api.entities.Album;
import edu.spocinski.music_api.entities.Artist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlbumRepository extends JpaRepository<Album, Long> {

    List<Album> findByTitle(String title);

    List<Album> findByArtist(Artist musician);

    List<Album> findByReleaseYear(Integer releaseYear);

    List<Album> findByReleaseYearBetween(Integer startReleaseYear, Integer endReleaseYear);

    List<Album> findByNumTracks(Integer numTracks);

    List<Album> findByNumTracksGreaterThan(Integer numTracks);

    List<Album> findByNumTracksLessThan(Integer numTracks);
}
