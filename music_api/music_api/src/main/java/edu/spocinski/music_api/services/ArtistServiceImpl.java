package edu.spocinski.music_api.services;


import edu.spocinski.music_api.DTOs.AlbumDTO;
import edu.spocinski.music_api.DTOs.ArtistDTO;
import edu.spocinski.music_api.entities.Artist;
import edu.spocinski.music_api.exceptions.AlreadyExistsException;
import edu.spocinski.music_api.exceptions.NotFoundException;
import edu.spocinski.music_api.repos.ArtistRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistServiceImpl implements ArtistService {
    //    private  ArtistRepository repo;
    //
    //    @Autowired
    //    public AlbumServiceImpl(ArtistRepository ar){
    //        this.repo = ar;
    //    }
    private ArtistRepository repo;

    public ArtistServiceImpl(ArtistRepository repo) {
        this.repo = repo;
    }


    @Override
    public List<ArtistDTO> getAllArtists() {
        List<ArtistDTO> retVal = repo.findAll().stream().map(ArtistDTO::new).toList();
        if (retVal.isEmpty()){throw new NotFoundException("no artists in repo");}
        return retVal;
    }


    @Override
    public List<ArtistDTO> getArtistsWithName(String name) {
        List<Artist> artists = repo.findByNameContaining(name);
        if (artists.isEmpty()) {
            throw new NotFoundException("No artists matching name: " + name);
        }
        return artists.stream().map(ArtistDTO::new).toList();
    }

    @Override
    public List<ArtistDTO> getArtistsInGenre(String genreName) {
        List<Artist> artists = repo.findByGenreContaining(genreName);
        if (artists.isEmpty()) {
            throw new NotFoundException("No artists playing : " + genreName);
        }
        return artists.stream().map(ArtistDTO::new).toList();
    }

    @Override
    public List<ArtistDTO> getArtistsFromLocattion(String location) {
        List<Artist> artists = repo.findByOriginLocationContaining(location);
        if (artists.isEmpty()) {
            throw new NotFoundException("No artists from : " + location);
        }
        return artists.stream().map(ArtistDTO::new).toList();

    }

    @Override
    public List<AlbumDTO> getAlbumsBy(String artistName) {
        Artist artist=  repo.findByNameContaining(artistName).getFirst();
        if (artist == null) {
            throw new NotFoundException("No artists with name  : " + artistName);
        }
        return artist.getAlbums().stream().map(AlbumDTO::new).toList();
    }

    @Transactional
    @Override
    public ArtistDTO createArtists(Artist newArtist) {
        Artist existing = repo.findByName(newArtist.getName());
        if (existing != null){
            throw new AlreadyExistsException("Arists already exists with name: " + existing.getName());
        }
        repo.save(newArtist);
        return new ArtistDTO(newArtist);
    }

    @Override
    public ArtistDTO removeArtist(String artistName) {
        Artist a = repo.findByName(artistName);
        if (a== null){ throw new RuntimeException("artist doesnt exist in db");}
        repo.delete(a);
        return new ArtistDTO(a);
    }

    //    @Override
    //    public MuseumRoomDTO removeMuseumRoom(String roomName) {
    //        MuseumRoom room = roomRepo.findByRoomName(roomName);
    //        roomRepo.delete(room);
    //        return new MuseumRoomDTO(room);
    //    }
}

//@Transactional
//@Override
//public MuseumRoomDTO createRoom(MuseumRoom room) {
//    MuseumRoom existingRoom = roomRepo.findByRoomName(room.getRoomName());
//    if (existingRoom != null) {
//        throw new AlreadyExistsException("Room already exists with name: " + room.getRoomName());
//    }
//
//    roomRepo.save(room);
//    return new MuseumRoomDTO(room);
//}



//  @Override
//    public List<MuseumRoomDTO> getRoomByFloor(String floorName) {
//        List<MuseumRoom> rooms = roomRepo.findByFloorContaining(floorName);
//        if (rooms.isEmpty()) {
//            throw new NotFoundException("No museum rooms matching floor: " + floorName);
//        }
//        return rooms.stream()
//                .map(MuseumRoomDTO::new)
//                .toList();
//    }

//    @Override
//    public List<ArtifactDTO> getArtifactsForRoom(String roomName) {
//        MuseumRoom room = roomRepo.findByRoomName(roomName);
//        if (room == null) {
//            throw new NotFoundException("No museum room matching: " + roomName);
//        }
//        return room.getArtifacts()
//                .stream()
//                .map(ArtifactDTO::new)
//                .toList();
//    }


//@Service
//public class AlbumServiceImpl implements AlbumService{
//    private  ArtistRepository repo;
//
//    @Autowired
//    public AlbumServiceImpl(ArtistRepository ar){
//        this.repo = ar;
//    }
//
//    @Override
//    public List<ArtistDTO> getAllArtists() {
//
//        List<repo.findall();
//    }
//
//
//}