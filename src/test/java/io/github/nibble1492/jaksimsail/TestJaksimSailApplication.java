package io.github.nibble1492.jaksimsail;

import org.springframework.boot.SpringApplication;

public class TestJaksimSailApplication {

    public static void main(String[] args) {
        SpringApplication.from(JaksimSailApplication::main)
                .with(TestcontainersConfiguration.class)
                .run(args);
    }
}
