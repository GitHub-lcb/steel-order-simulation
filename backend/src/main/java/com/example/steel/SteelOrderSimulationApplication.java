package com.example.steel;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.steel.mapper")
public class SteelOrderSimulationApplication {
    public static void main(String[] args) {
        SpringApplication.run(SteelOrderSimulationApplication.class, args);
    }
}
