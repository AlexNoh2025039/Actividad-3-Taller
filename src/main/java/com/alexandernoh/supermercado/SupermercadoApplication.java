package com.alexandernoh.supermercado;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class SupermercadoApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SupermercadoApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        log.info("Todo funciona...");

        /*
        * admin:
        * correo admin@gmail.com
        * contra admin123
        * si se requieren de mas administradores se puede hacer desde la vista de admin
        * en el register solo se pueden crear de rango usuario
        * */



    }
}
