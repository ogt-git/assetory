package com.project.assetory.ops.config;

import com.project.assetory.ops.discord.DiscordWebhookClient;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(OpsAlertProperties.class)
public class OpsAlertConfig {

    @Bean
    DiscordWebhookClient discordWebhookClient(OpsAlertProperties properties) {
        return new DiscordWebhookClient(properties.discord());
    }
}
