package com.portfolio.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication is shorthand for three annotations:
//  - @Configuration      -> this class can define beans
//  - @EnableAutoConfiguration -> Spring guesses sensible defaults from your dependencies
//  - @ComponentScan      -> Spring scans this package (and sub-packages) for
//                            @Component / @Service / @Repository / @RestController classes
@SpringBootApplication
public class PortfolioBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(PortfolioBackendApplication.class, args);
        // What happens on run:
        // 1. Spring boots an embedded Tomcat server (default port 8080)
        // 2. It scans com.portfolio.backend.* for annotated classes
        // 3. It builds the "application context" (a container of all your beans)
        // 4. It wires them together via dependency injection
        // 5. data.sql seeds the H2 database
        // Your API is then live at http://localhost:8080
    }
}
