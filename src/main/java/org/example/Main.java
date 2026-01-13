package org.example; // Lub com.example.sevice - zależy jak nazwałeś pakiet przy tworzeniu projektu

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MiniBank {


    public MiniBank() {


    }

    public static void main(String[] args) {
        SpringApplication.run(MiniBank.class, args);
    }
}