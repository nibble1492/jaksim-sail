package io.github.nibble1492.jaksimsail;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest(properties = "discord.enabled=false")
class JaksimSailApplicationTests {

    @Test
    void contextLoads() {}
}
