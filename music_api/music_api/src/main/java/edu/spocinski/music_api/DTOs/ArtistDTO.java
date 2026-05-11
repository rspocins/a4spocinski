package edu.spocinski.music_api.DTOs;

import edu.spocinski.music_api.entities.Album;
import edu.spocinski.music_api.entities.Artist;

import java.util.ArrayList;
import java.util.List;

public class ArtistDTO {


    private  String name;
    private String genre;
    private String originLocation;
    private List<String> albums = new ArrayList<>();

    public ArtistDTO(Artist a){
        this.name = a.getName();
        this.genre = a.getGenre();
        this.originLocation = a.getOriginLocation();
        a.getAlbums().forEach(
                album  -> this.albums.add(album.getTitle()));
    }
}
