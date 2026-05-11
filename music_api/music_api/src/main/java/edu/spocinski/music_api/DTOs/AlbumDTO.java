package edu.spocinski.music_api.DTOs;

import edu.spocinski.music_api.entities.Album;
import edu.spocinski.music_api.entities.Artist;

import java.util.ArrayList;
import java.util.List;

public class AlbumDTO {
    private String title;
    private Integer releaseYear;
    private Integer numTracks;
    private ArtistDTO artistdto;


    public AlbumDTO(Album a){
        this.title = a.getTitle();
        this.releaseYear = a.getReleaseYear();
        this.numTracks = a.getNumTracks();
        this.artistdto = new ArtistDTO(a.getArtist());
    }


}
//    public ArtifactDTO(Artifact artifact) {
//        this.name = artifact.getName();
//        this.origin = artifact.getOrigin();
//        this.year = artifact.getYear();
//        this.museumRoomDTO = new MuseumRoomDTO(artifact.getMuseumRoom());
//    }