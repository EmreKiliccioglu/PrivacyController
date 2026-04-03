package com.emre.privacycontrol;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EntityScan(basePackages = { "com.emre" })
@EnableJpaRepositories(basePackages = { "com.emre" })
@ComponentScan(basePackages = { "com.emre" })
@SpringBootApplication
public class PrivacyControlBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(PrivacyControlBackendApplication.class, args);
    }

}
