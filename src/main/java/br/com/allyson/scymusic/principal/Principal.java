package br.com.allyson.scymusic.principal;

import br.com.allyson.scymusic.model.Artist;
import br.com.allyson.scymusic.model.ArtistData;
import br.com.allyson.scymusic.model.Music;
import br.com.allyson.scymusic.model.MusicData;
import br.com.allyson.scymusic.repository.ArtistRepository;
import br.com.allyson.scymusic.repository.MusicRepository;
import br.com.allyson.scymusic.service.ApiUsage;
import br.com.allyson.scymusic.service.ConvertData;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {
    private ArtistRepository artistRepository;
    private MusicRepository musicRepository;

    private Scanner scanner = new Scanner(System.in);

    private ApiUsage api = new ApiUsage();
    private ConvertData conversor = new ConvertData();

    List<Artist> artists = new ArrayList<>();
    List<Music> musics = new ArrayList<>();

    private final String BASE_URL = "https://api.audiometa.io/v1/";

    public Principal(ArtistRepository artistRepository, MusicRepository musicRepository) {
        this.artistRepository = artistRepository;
        this.musicRepository = musicRepository;
    }

    public void showMenu(){
        int userInput = -1;

        while (userInput != 0){
            var menu = """
                    Hello! Welcome to my system.
                    1 | register artists
                    2 | register musics
                    3 | List musics
                    4 | Search musics by artist
                    5 | Search artist info
                    ==============================
                    0 | leave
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
                case 3:
                    listMusics();
                    break;
                case 4:
                    searchMusicsByArtist();
                    break;
                case 5:
                    System.out.println("work in progress!");
                    break;
                case 0:
                    System.out.println("adios");
                    break;
                default:
                    System.out.println("invalid input. Please, try again.");
            }
        }
    }

    private void listArtists(){
        artists = artistRepository.findAll();
        artists.stream()
                .forEach(a -> System.out.println(a.getName()));
    }

    private void registerArtists() {
        System.out.println("Who are you looking for?");
        var userArtist = scanner.nextLine();

        var json = api.getData(BASE_URL + "search?q=" + userArtist.replace(" ", "+") +"&type=artist&limit=1");
        ArtistData artistData = conversor.getData(json, ArtistData.class);
        Artist artist = new Artist(artistData);
        artistRepository.save(artist);
    }

    private void registerMusics() {
        listArtists();
        System.out.println("From what artist?");
        var userArtist = scanner.nextLine();

        Optional<Artist> artist = artists.stream()
                .filter(a -> a.getName().toLowerCase().contains(userArtist.toLowerCase()))
                .findFirst();

        if(artist.isPresent()){
            var foundedArtist = artist.get();

            var json = api.getData(BASE_URL + "artists/" + foundedArtist.getAudiomackID() + "/tracks");
            MusicData musicData = conversor.getData(json, MusicData.class);
            List<Music> musics = musicData.items().stream()
                    .map(m -> new Music(m))
                    .collect(Collectors.toList());

            foundedArtist.setMusics(musics);
            artistRepository.save(foundedArtist);
        } else{
            System.out.println("Artist not founded.");
        }
    }

    private void listMusics(){
        musics = musicRepository.findAll();
        musics.stream()
                .forEach(m -> System.out.println(m.getName() + " | " + m.getArtist().getName()+"\n"));
    }

    private void searchMusicsByArtist() {
        listArtists();
        System.out.println("Who are you looking for?");
        var userArtist = scanner.nextLine();

        Optional<Artist> artist = artists.stream()
                .filter(a -> a.getName().toLowerCase().contains(userArtist.toLowerCase()))
                .findFirst();

        if(artist.isPresent()){
            var foundedArtist = artist.get();

            var musicArtist = musicRepository.findByArtist_Id(foundedArtist.getId());
            musicArtist.stream()
                    .forEach(m -> System.out.println(m.getName() + " | " + m.getArtist().getName()+"\n"));
        }
    }
}
