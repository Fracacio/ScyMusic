package br.com.allyson.scymusic.model;

import jakarta.persistence.*;

@Entity
public class Music {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String audiomackID;
    private String name;
    private Integer popularity;

    @ManyToOne
    private Artist artist;

    public Music(MusicData.Items musicData) {
        this.popularity = musicData.popularity();
        this.name = musicData.name();
        this.audiomackID = musicData.audiomackID();
    }

    public Music() {}

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getAudiomackID() {
        return audiomackID;
    }

    public void setAudiomackID(String audiomackID) {
        this.audiomackID = audiomackID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPopularity() {
        return popularity;
    }

    public void setPopularity(Integer popularity) {
        this.popularity = popularity;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }
}
