package io.github.nibble1492.jaksimsail;

import java.util.Collections;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.interactions.commands.build.Commands;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// 디스코드 봇(JDA)을 스프링 빈으로 만든다
@Configuration
public class DiscordConfig {
    @Bean(destroyMethod = "shutdown")
    @ConditionalOnProperty(name = "discord.enabled", havingValue = "true", matchIfMissing = true)
    public JDA jda(
            @Value("${discord.token}") String token,
            @Value("${discord.guild-id}") String guildId,
            PingCommandListener listener)
            throws InterruptedException {
        JDA jda = JDABuilder.createLight(token, Collections.emptyList())
                .addEventListeners(listener)
                .build();
        jda.awaitReady();

        Guild guild = jda.getGuildById(guildId);
        if (guild == null) {
            jda.shutdown();
            throw new IllegalStateException(
                    "디스코드 서버를 찾을 수 없습니다. DISCORD_GUILD_ID 값(" + guildId + ")이 맞는지, 봇이 그 서버에 초대돼 있는지 확인하세요.");
        }

        guild.updateCommands()
                .addCommands(Commands.slash("ping", "봇이 살아 있는지 확인한다"))
                .queue();
        return jda;
    }
}
