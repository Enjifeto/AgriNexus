package com.agrinexus.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.agrinexus")
@EntityScan("com.agrinexus.infrastructure.entity")
@EnableJpaRepositories("com.agrinexus.infrastructure.repository")
public class AgriNexusApplication {

    public static void main(String[] args) {
        SpringApplication.run(AgriNexusApplication.class, args);
    }
}
