package dev.genyo.bot;

import dev.genyo.bot.commands.helpers.CommandsManager;
import dev.genyo.bot.core.Config;
import dev.genyo.bot.network.GitHubFetcher;
import io.github.cdimascio.dotenv.Dotenv;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.requests.GatewayIntent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.security.auth.login.LoginException;

public class Main {

    public static final Logger LOG = LoggerFactory.getLogger("genyo-bot");

    public static String BOT_TOKEN;
    public static JDA JDA;

    public static Config CONFIG;
    public static Guild GENYO_GUILD;
    public static GitHubFetcher FETCHER;

    public static void main(String[] args) {
        LOG.info("Starting Genyo bot...");

        Dotenv dotenv = Dotenv.load();
        BOT_TOKEN = dotenv.get("BOT_TOKEN");
        CONFIG = new Config();
        FETCHER = new GitHubFetcher();

        try {
            // JDA
            JDA = JDABuilder.createDefault(BOT_TOKEN)
                    .enableIntents(GatewayIntent.MESSAGE_CONTENT, GatewayIntent.GUILD_MEMBERS)
                    .setActivity(Activity.playing("Genyo"))
                    .addEventListeners(new EventListener())
                    .build();

            JDA.awaitReady();

            GENYO_GUILD = JDA.getGuildById(1526556880879751239L);

            CommandsManager.registerCommands();
        } catch (Exception e) {
            LOG.error(e.getMessage());
        }
    }

}
