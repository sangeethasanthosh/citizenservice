package com.microservice.patters.citizenservicemaven;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.query.Procedure;

@SpringBootApplication

public class CitizenServiceMavenApplication {

    public static void main(String[] args) {
        SpringApplication.run(CitizenServiceMavenApplication.class, args);
    }

}
