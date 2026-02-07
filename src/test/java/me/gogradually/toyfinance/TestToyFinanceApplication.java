package me.gogradually.toyfinance;

import org.springframework.boot.SpringApplication;

public class TestToyFinanceApplication {

    public static void main(String[] args) {
        SpringApplication.from(ToyFinanceApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
