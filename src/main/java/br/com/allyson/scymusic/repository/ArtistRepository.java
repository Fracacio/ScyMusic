package br.com.allyson.scymusic.repository;

import br.com.allyson.scymusic.model.Artist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtistRepository extends JpaRepository<Artist, Long> {
}
