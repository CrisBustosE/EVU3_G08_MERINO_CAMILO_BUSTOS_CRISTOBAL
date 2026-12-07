package cl.ipss.gestionpracticas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class GestionPracticasApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionPracticasApplication.class, args);
	}

}
