package com.mfeo.cafe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class NifoCafeApplication {

    public static void main(String[] args) {
        SpringApplication.run(NifoCafeApplication.class, args);
    }
}
