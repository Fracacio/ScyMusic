package br.com.allyson.scymusic;

import br.com.allyson.scymusic.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScymusicApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScymusicApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal();
		principal.showMenu();
	}
}
