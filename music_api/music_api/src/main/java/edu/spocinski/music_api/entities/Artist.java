package edu.spocinski.music_api.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Artist {
    public Artist(String name, String genre, String location) {
        this.name = name;
        this.genre = genre;
        this.originLocation = location;
    }
/// ///        Artist taylor = new Artist("Taylor Swift", "Pop", "Reading, PA");
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getOriginLocation() {
        return originLocation;
    }

    public void setOriginLocation(String originLocation) {
        this.originLocation = originLocation;
    }

    public List<Album> getAlbums() {
        return albums;
    }

    public void setAlbums(List<Album> albums) {
        this.albums = albums;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String genre;

    @Column(nullable = false)
    private String originLocation;

    @OneToMany(mappedBy = "artist", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Album> albums = new ArrayList<>();

    public Artist(){}

    public Artist(Long id, String name, String genre, String originLocation, List<Album> albums) {
        this.id = id;
        this.name = name;
        this.genre = genre;
        this.originLocation = originLocation;
        this.albums = albums;
    }

    public void addAlbum(Album album) {
        album.setArtist(this);
        albums.add(album);
    }
}
