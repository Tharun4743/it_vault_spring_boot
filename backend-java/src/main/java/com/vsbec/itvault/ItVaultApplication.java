package com.vsbec.itvault;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class ItVaultApplication {

    public static void main(String[] args) {
        SpringApplication.run(ItVaultApplication.class, args);
    }
}
