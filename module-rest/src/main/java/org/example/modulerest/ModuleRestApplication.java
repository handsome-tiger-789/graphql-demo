package org.example.modulerest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication(scanBasePackages = "org.example")
@EntityScan(basePackages = "org.example")
public class ModuleRestApplication {

    public static void main(String[] args) {
        SpringApplication.run(ModuleRestApplication.class, args);
    }

}
