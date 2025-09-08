package com.catalogo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("com.catalogo.infrastructure.persistence")
@EnableJpaRepositories("com.catalogo.infrastructure.persistence")
public class CatalogoProductosApplication {
    public static void main(String[] args) {
        SpringApplication.run(CatalogoProductosApplication.class, args);
    }
}
