package edu.spocinski.music_api.services;

import edu.spocinski.music_api.DTOs.AlbumDTO;
import edu.spocinski.music_api.DTOs.ArtistDTO;
import edu.spocinski.music_api.entities.Artist;

import java.util.List;

public interface ArtistService {
    List<ArtistDTO> getAllArtists();

    List<ArtistDTO> getArtistsWithName(String name);

    List<ArtistDTO> getArtistsInGenre(String genreName);

    List<ArtistDTO> getArtistsFromLocattion(String location);

    List<AlbumDTO> getAlbumsBy(String artistName);

    ArtistDTO createArtists(Artist newArtist);

    ArtistDTO removeArtist(String artistName);
}
