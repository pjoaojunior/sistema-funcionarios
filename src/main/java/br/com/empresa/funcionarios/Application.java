package br.com.empresa.funcionarios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		// Inicia o Spring Boot — sobe o Tomcat na porta 8080
        // Registra todos os Controllers, Services, Repositories
        // Fica aguardando requisições...
		SpringApplication.run(Application.class, args);
	}

}
