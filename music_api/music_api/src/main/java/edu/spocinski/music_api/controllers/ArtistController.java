package edu.spocinski.music_api.controllers;

import edu.spocinski.music_api.DTOs.AlbumDTO;
import edu.spocinski.music_api.DTOs.ArtistDTO;
import edu.spocinski.music_api.entities.Artist;
import edu.spocinski.music_api.exceptions.AlreadyExistsException;
import edu.spocinski.music_api.exceptions.ApiExceptionDTO;
import edu.spocinski.music_api.exceptions.NotFoundException;
import edu.spocinski.music_api.services.AlbumService;
import edu.spocinski.music_api.services.ArtistService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/artists")
public class ArtistController {

    private final ArtistService artistService;

    public ArtistController(ArtistService as1, AlbumService as2){
        artistService = as1;
    }

    @GetMapping("/all")
    public List<ArtistDTO> getallArtists(){
        return artistService.getAllArtists();
    }

    @GetMapping("/name/{name}")
    public List<ArtistDTO> getAllWithName(@PathVariable String name){

        return artistService.getArtistsWithName(name);
    }

    @GetMapping("/genre/{genre}")
    public List<ArtistDTO> getAllInGenre(@PathVariable String genre){
        return artistService.getArtistsInGenre(genre);
    }

    @GetMapping("/originLocation/{originLocation}")
    public List<ArtistDTO> getAllFromLoc(@PathVariable String originLocation){
        return artistService.getArtistsFromLocattion(originLocation);
    }

    @GetMapping("/{artistName}/albums")
    public List<AlbumDTO> getAlbumsBy(@PathVariable String artistName ){
        return artistService.getAlbumsBy(artistName);
    }

    @PostMapping("/add")
    public ArtistDTO createArtist(@RequestBody Artist newArtist){
        return artistService.createArtists(newArtist);
    }

    @DeleteMapping("/delete/{artistName}")
    public ArtistDTO rmvArtist(@PathVariable String artistName){
        return artistService.removeArtist(artistName);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<?> handleNotFoundException(
            NotFoundException ex, HttpServletRequest request) {
        ApiExceptionDTO apiExceptionDto = new ApiExceptionDTO(
                ex.getMessage(),
                HttpStatus.NOT_FOUND.value(),
                request.getRequestURI(),
                ex.getClass().getSimpleName()
        );
        return new ResponseEntity<>(apiExceptionDto, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(AlreadyExistsException.class)
    public ResponseEntity<?> handleNotFoundException(
            AlreadyExistsException ex, HttpServletRequest request) {
        ApiExceptionDTO apiExceptionDto = new ApiExceptionDTO(
                ex.getMessage(),
                HttpStatus.CONFLICT.value(),
                request.getRequestURI(),
                ex.getClass().getSimpleName()
        );
        return new ResponseEntity<>(apiExceptionDto, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleNotFoundException(
            Exception ex, HttpServletRequest request) {
        ApiExceptionDTO apiExceptionDto = new ApiExceptionDTO(
                ex.getMessage(),
                HttpStatus.BAD_REQUEST.value(),
                request.getRequestURI(),
                ex.getClass().getSimpleName()
        );
        return new ResponseEntity<>(apiExceptionDto, HttpStatus.BAD_REQUEST);
    }

//    @DeleteMapping("/{roomName}")
//    public MuseumRoomDTO removeArtifactFromRoom(@PathVariable String roomName) {
//        return roomService.removeMuseumRoom(roomName);
//    }




    //   @PostMapping
    //    public MuseumRoomDTO createRoom(@RequestBody MuseumRoom room) {
    //        return roomService.createRoom(room);
    //    }
    //    @PostMapping("/room/{roomName}")
    //    public ArtifactDTO addArtifactToRoom(@PathVariable String roomName, @RequestBody Artifact artifact) {
    //        return artifactService.addArtifactToRoom(roomName, artifact);
    //    }

        //    @GetMapping("/artifacts/{roomName}")
    //    public List<ArtifactDTO> getArtifactsForRoom(@PathVariable String roomName) {
    //        return artifactService.getArtifactsForRoom(roomName);
    //    }



}
