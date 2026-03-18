package com.example.eopms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableMethodSecurity
public class EopmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(EopmsApplication.class, args);
    }

}
