package edu.spocinski.music_api.controllers;


import edu.spocinski.music_api.DTOs.AlbumDTO;
import edu.spocinski.music_api.entities.Album;
import edu.spocinski.music_api.services.AlbumService;
import edu.spocinski.music_api.services.ArtistService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/albums")
public class AlbumController {

    //private ArtistService musicianService;
    private AlbumService albumService;

    public AlbumController(ArtistService art, AlbumService alb){
        //this.musicianService = art;
        this.albumService = alb;
    }

    @GetMapping("/all")
    public List<AlbumDTO> allAlbums(){
        return albumService.getAllAlbums();
    }

    @GetMapping("/title/{albumTitle}")
    public List<AlbumDTO> titled(@PathVariable String albumTitle){
        return albumService.getTitled(albumTitle);
    }

    @GetMapping("/artist/{artistName}")
    public List<AlbumDTO> albumsFrom(@PathVariable String artistName){

        return albumService.getAlbumsFromArtist(artistName);
    }

    @GetMapping("/releaseYear/{releaseYear}")
    public List<AlbumDTO> albumsFromYear(@PathVariable Integer releaseYear){
        return albumService.getAlbumsFromYear(releaseYear);
    }

    @GetMapping("/releaseYearBetween/{startReleaseYear}/{endReleaseYear}")
    public List<AlbumDTO> albumsBetweenYear(@PathVariable Integer startReleaseYear, @PathVariable Integer endReleaseYear){
        return albumService.getAlbumsBetweenYears(startReleaseYear, endReleaseYear);
    }
    @GetMapping("/numTracks/{numTracks}")
    public List<AlbumDTO> albumsWithNTracks(@PathVariable Integer numTracks){
        return albumService.getAlbumsWithNTracks(numTracks);
    }

    @GetMapping("/numTracksGreaterThan/{numTracks}")
    public List<AlbumDTO> albumsWithMoreThanNTracks(@PathVariable Integer numTracks){
        return albumService.getAlbumsWithMoreThanNTracks(numTracks);
    }
    @GetMapping("/numTracksLessThan/{numTracks}")
    public List<AlbumDTO> albumsWithLessThanNTracks(@PathVariable Integer numTracks){
        return albumService.getAlbumsWithLessThanNTracks(numTracks);
    }
    @PostMapping("/artist/{artistName}")
    public AlbumDTO addArtistToAlbum(@PathVariable String artistName, @RequestBody Album album){
        return albumService.addArtistToAlbum(artistName, album);
    }

    //    @PostMapping("/room/{roomName}")
    //    public ArtifactDTO addArtifactToRoom(@PathVariable String roomName, @RequestBody Artifact artifact) {
    //        return artifactService.addArtifactToRoom(roomName, artifact);
    //    }
    //


    //    @GetMapping("/betweenYear/{startYear}/{endYear}")
    //    public List<ArtifactDTO> getByYearBetween(@PathVariable Integer startYear, @PathVariable Integer endYear) {
    //        return artifactService.getArtifactByYearBetween(startYear, endYear);
    //    }






}

