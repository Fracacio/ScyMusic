package br.com.allyson.scymusic.principal;

import br.com.allyson.scymusic.model.ArtistData;
import br.com.allyson.scymusic.service.ApiUsage;
import br.com.allyson.scymusic.service.ConvertData;

import java.util.Scanner;

public class Principal {
    private Scanner scanner = new Scanner(System.in);

    private ApiUsage api = new ApiUsage();
    private ConvertData conversor = new ConvertData();

    public void showMenu(){
        int userInput = -1;

        while (userInput != 0){
            var menu = """
                    Hello! Welcome to my system.
                    1 | register artists
                    2 | register musics
                    """;

            System.out.println(menu);
            userInput = scanner.nextInt();
            scanner.nextLine();

            switch(userInput){
                case 1:
                    registerArtists();
                    break;
                case 2:
                    registerMusics();
                    break;
                case 0:
                    System.out.println("adios");
                    break;
                default:
                    System.out.println("invalid input. Please, try again.");
            }
        }
    }

    private void registerArtists() {
        System.out.println("yo mickeyy");
        var json = api.getData("https://api.audiometa.io/v1/search?q=drake&type=artist&limit=1");
        ArtistData artistData = conversor.getData(json, ArtistData.class);

        System.out.println(artistData);
    }

    private void registerMusics() {

    }
}
