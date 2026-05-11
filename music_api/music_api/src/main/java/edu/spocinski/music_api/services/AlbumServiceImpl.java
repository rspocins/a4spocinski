package edu.spocinski.music_api.services;


import edu.spocinski.music_api.DTOs.AlbumDTO;
import edu.spocinski.music_api.entities.Album;
import edu.spocinski.music_api.entities.Artist;
import edu.spocinski.music_api.exceptions.NotFoundException;
import edu.spocinski.music_api.repos.AlbumRepository;
import edu.spocinski.music_api.repos.ArtistRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
/// //////
/// ///
/// /////
/// /////
/// ///////
///
/// //
///
///
///
///
///
///
@Service
public class AlbumServiceImpl implements AlbumService{
    private ArtistRepository musicianRepo;
    private AlbumRepository albumRepo;

    @Autowired
    public AlbumServiceImpl(ArtistRepository ar1, AlbumRepository ar2){
        this.albumRepo = ar2;
        this.musicianRepo = ar1;
    }

    @Override
    public List<AlbumDTO> getAllAlbums() {
                if (albumRepo.count() == 0) {
            throw new NotFoundException("No artifacts found");
        }
        return albumRepo.findAll().stream().map(AlbumDTO::new).toList();
    }

    @Override
    public List<AlbumDTO> getTitled(String albumTitle) {
        List<Album> retVal = albumRepo.findByTitle(albumTitle);
        if (retVal.isEmpty()){throw new NotFoundException("No albums titled: "+albumTitle);}
        return retVal.stream().map(AlbumDTO::new).toList();
    }

    @Override
    public List<AlbumDTO> getAlbumsFromArtist(String atristName) {
        Artist artie = musicianRepo.findByName(atristName);
        if (artie == null){throw new NotFoundException("No albums from: "+atristName);}

        List<Album> retVal = albumRepo.findByArtist(artie);
        if (retVal.isEmpty()){throw new NotFoundException("No albums from: "+atristName);}
        return retVal.stream().map(AlbumDTO::new).toList();    }


    @Override
    public List<AlbumDTO> getAlbumsFromYear(Integer releaseYear) {
        List<Album> retVal = albumRepo.findByReleaseYear(releaseYear);
        if (retVal.isEmpty()){throw new NotFoundException("No albums made in year : "+releaseYear.toString());}
        return retVal.stream().map(AlbumDTO::new).toList();    }


    @Override
    public List<AlbumDTO> getAlbumsBetweenYears(Integer startReleaseYear, Integer endReleaseYear) {
        List<Album> retVal = albumRepo.findByReleaseYearBetween(startReleaseYear, endReleaseYear);
        if (retVal.isEmpty()){throw new NotFoundException("No albums made between years : "+startReleaseYear.toString() +", "+ endReleaseYear.toString());}
        return retVal.stream().map(AlbumDTO::new).toList();    }


    @Override
    public List<AlbumDTO> getAlbumsWithNTracks(Integer numTracks) {
        List<Album> retVal = albumRepo.findByNumTracks(numTracks);
        if (retVal.isEmpty()) { throw new NotFoundException("No albums with "+ numTracks.toString() + " tracks. ");}
        return retVal.stream().map(AlbumDTO::new).toList();    }


    @Override
    public List<AlbumDTO> getAlbumsWithMoreThanNTracks(Integer numTracks) {
        List<Album> retVal = albumRepo.findByNumTracksGreaterThan(numTracks);
        if (retVal.isEmpty()) { throw new NotFoundException("No albums with greatee than  "+ numTracks.toString() + " tracks. ");}
        return retVal.stream().map(AlbumDTO::new).toList();    }


    @Override
    public List<AlbumDTO> getAlbumsWithLessThanNTracks(Integer numTracks) {
        List<Album> retVal = albumRepo.findByNumTracksLessThan(numTracks);
        if (retVal.isEmpty()) { throw new NotFoundException("No albums with less than "+ numTracks.toString() + " tracks. ");}
        return retVal.stream().map(AlbumDTO::new).toList();    }


    @Transactional
    @Override
    public AlbumDTO addArtistToAlbum(String artistName, Album album) {
        Artist artist = musicianRepo.findByName(artistName);
        if (artist == null){ throw new NotFoundException(artistName + ": cant find this artists");}
        album.setArtist(artist);
        albumRepo.save(album);
        return new AlbumDTO(albumRepo.findByTitle(album.getTitle()).getFirst());


}
//    }
//
//    @Transactional
//    @Override
//    public ArtifactDTO addArtifactToRoom(String roomName, Artifact artifact) {
//        MuseumRoom room = roomRepo.findByRoomName(roomName);
//        if (room == null) {
//            throw new NotFoundException("No museum room matching: " + roomName);
//        }
//        room.addArtifact(artifact);
//        roomRepo.save(room);
//        return new ArtifactDTO(
//                artifactRepo.findByName(artifact.getName()));
//    }

    //    @Override
    //    public List<ArtifactDTO> getArtifactByYearAfter(Integer year) {
    //        List<Artifact> artifacts = artifactRepo.findByYearAfter(year);
    //        if (artifacts.isEmpty()) {
    //            throw new NotFoundException("No artifacts found after year: " + year);
    //        }
    //        return artifacts.stream()
    //                .map(ArtifactDTO::new)
    //                .toList();
    //    }



    //    @Override
    //    public List<ArtifactDTO> getArtifactByYearBetween(Integer startYear, Integer endYear) {
    //        List<Artifact> artifacts = artifactRepo.findByYearBetween(startYear, endYear);
    //        if (artifacts.isEmpty()) {
    //            throw new NotFoundException("No artifacts found between years " + startYear + " and " + endYear);
    //        }
    //        return artifacts.stream()
    //                .map(ArtifactDTO::new)
    //                .toList();
    //    }


//  @Override
//    public List<ArtifactDTO> getAllArtifacts() {
//        if (artifactRepo.count() == 0) {
//            throw new NotFoundException("No artifacts found");
//        }
//
//        return artifactRepo.findAll()
//                .stream()
//                .map(ArtifactDTO::new)
//                .toList();
//    }

}
//   @Override
//    public List<MuseumRoomDTO> getAllRooms() {
//        List<MuseumRoom> rooms = roomRepo.findAll();
//        if (rooms.isEmpty()) {
//            throw new NotFoundException("No rooms found");
//        }
//        return rooms.stream()
//                .map(MuseumRoomDTO::new)
//                .toList();
//    }