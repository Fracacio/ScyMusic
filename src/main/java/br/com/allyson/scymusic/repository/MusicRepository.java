package br.com.allyson.scymusic.repository;

import br.com.allyson.scymusic.model.Music;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MusicRepository extends JpaRepository<Music, Long> {
}
