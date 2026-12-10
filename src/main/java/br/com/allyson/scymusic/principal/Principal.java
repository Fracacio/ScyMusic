package br.com.allyson.scymusic.principal;

import br.com.allyson.scymusic.model.ArtistData;
import br.com.allyson.scymusic.service.ApiUsage;
import br.com.allyson.scymusic.service.ConvertData;

public class Principal {
    private ApiUsage api = new ApiUsage();
    private ConvertData conversor = new ConvertData();

    public void showMenu(){
        System.out.println("yo mickeyy");
        var json = api.getData("https://api.audiometa.io/v1/search?q=drake&type=artist&limit=1");
        ArtistData artistData = conversor.getData(json, ArtistData.class);

        System.out.println(artistData);
    }
}
