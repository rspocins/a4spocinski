package edu.spocinski.music_api.services;

import edu.spocinski.music_api.DTOs.AlbumDTO;
import edu.spocinski.music_api.DTOs.ArtistDTO;
import edu.spocinski.music_api.entities.Album;
import jakarta.transaction.Transactional;

import java.util.List;

public interface AlbumService {
    List<AlbumDTO> getAllAlbums();

    List<AlbumDTO> getTitled(String albumTitle);


    List<AlbumDTO> getAlbumsFromArtist(String atristName);

    List<AlbumDTO> getAlbumsFromYear(Integer releaseYear);

    List<AlbumDTO> getAlbumsBetweenYears(Integer startReleaseYear, Integer endReleaseYear);

    List<AlbumDTO> getAlbumsWithNTracks(Integer numTracks);

    List<AlbumDTO> getAlbumsWithMoreThanNTracks(Integer numTracks);

    List<AlbumDTO> getAlbumsWithLessThanNTracks(Integer numTracks);

    @Transactional
    AlbumDTO addArtistToAlbum(String artistName, Album album);
}
