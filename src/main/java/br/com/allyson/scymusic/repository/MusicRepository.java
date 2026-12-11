package br.com.allyson.scymusic.repository;

import br.com.allyson.scymusic.model.Music;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MusicRepository extends JpaRepository<Music, Long> {
    List<Music> findByArtist_Id(Long artistId);
}
