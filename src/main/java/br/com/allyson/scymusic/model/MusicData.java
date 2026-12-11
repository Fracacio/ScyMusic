package br.com.allyson.scymusic.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MusicData(List<Items> items) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Items(@JsonAlias("id") String audiomackID,
                        String name,
                        Integer popularity){}
}
