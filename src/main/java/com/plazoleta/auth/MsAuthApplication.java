package com.plazoleta.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada del microservicio de autenticacion.
 */
@SpringBootApplication
public class MsAuthApplication {

    public static void main(final String[] args) {
        SpringApplication.run(MsAuthApplication.class, args);
    }
}
