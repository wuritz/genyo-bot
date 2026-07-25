package dev.genyo.bot;

import dev.genyo.bot.commands.status.StatusButtonListener;
import dev.genyo.bot.commands.helpers.CommandListener;
import dev.genyo.bot.commands.status.StatusModalListener;
import io.github.cdimascio.dotenv.Dotenv;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.requests.GatewayIntent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JDAConfig {

    @Bean
    public JDA jda() throws InterruptedException {
        Main.LOG.info("Intializing JDA...");

        String token = Dotenv.load().get("BOT_TOKEN");

        JDA jda = JDABuilder.createDefault(token)
                .enableIntents(GatewayIntent.MESSAGE_CONTENT, GatewayIntent.GUILD_MEMBERS)
                .setActivity(Activity.playing("Genyo"))
                .addEventListeners(new CommandListener())
                .addEventListeners(new StatusModalListener())
                .addEventListeners(new StatusButtonListener())
                .build();

        jda.awaitReady();
        Main.LOG.info("JDA Ready!");

        return jda;
    }

}
