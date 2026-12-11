package br.com.allyson.scymusic.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Music {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String audiomackID;
    private String name;
    private Integer popularity;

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
}
