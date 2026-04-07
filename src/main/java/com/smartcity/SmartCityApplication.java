package com.smartcity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SmartCityApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartCityApplication.class, args);
        System.out.println("==========================================");
        System.out.println(" Smart City Backend Started Successfully!");
        System.out.println(" URL: http://localhost:8080/api");
        System.out.println("==========================================");
    }
}
