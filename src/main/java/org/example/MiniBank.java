package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MiniBank {


    public MiniBank(TransferService transferService) {
//        transferService.transfer(1, 2, 100.0);
//        transferService.transfer(2, 3, 9000.0);
//        transferService.transfer(3, 4, 10.0);
//        transferService.transfer(4, 1, 10.0);
//        transferService.transfer(1, 2, -100.0);


    }

    public static void main(String[] args) {
        SpringApplication.run(MiniBank.class, args);
    }
}