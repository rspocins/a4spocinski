package edu.spocinski.music_api.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
@Entity
public class Album {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private Integer releaseYear;

    @Column(nullable = false)
    private Integer numTracks;


    @ManyToOne
    @JoinColumn(name = "artist_id")
    @JsonIgnore
    private Artist artist;

    public Album(){}

    public Album(Long id, String title, Integer releaseYear, Integer numTracks, Artist artist) {
        this.id = id;
        this.title = title;
        this.releaseYear = releaseYear;
        this.numTracks = numTracks;
        this.artist = artist;
    }

    public Album(String title, int releaseYear, int numTracks) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.numTracks = numTracks;

    }
//        Album album1 = new Album("1989", 2014, 13); // Taylor Swift
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    public Integer getNumTracks() {
        return numTracks;
    }

    public void setNumTracks(Integer numTracks) {
        this.numTracks = numTracks;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }


    //Long id
    //o String title
    //o Integer releaseYear
    //o Integer numTracks
    //o Artist artist
}
