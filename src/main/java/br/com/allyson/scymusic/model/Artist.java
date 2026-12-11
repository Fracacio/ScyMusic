package br.com.allyson.scymusic.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "artist")
public class Artist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String audiomackID;
    private String name;
    private Integer popularity;

    @OneToMany(mappedBy = "artist", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Music> musics = new ArrayList<>();

    public Artist(ArtistData artistData) {
        this.audiomackID = artistData.artists().items().getFirst().audiomackID();
        this.name = artistData.artists().items().getFirst().name();
        this.popularity = artistData.artists().items().getFirst().popularity();
    }

    public Artist() {}

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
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

    public String getAudiomackID() {
        return audiomackID;
    }

    public void setAudiomackID(String audiomackID) {
        this.audiomackID = audiomackID;
    }

    public List<Music> getMusics() {
        return musics;
    }

    public void setMusics(List<Music> musics) {
        musics.forEach(m -> m.setArtist(this));
        this.musics = musics;
    }
}
