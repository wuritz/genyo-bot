package dev.genyo.bot;

import dev.genyo.bot.commands.helpers.CommandsRegister;
import dev.genyo.bot.core.Config;
import dev.genyo.bot.network.GitHubFetcher;
import jakarta.annotation.PostConstruct;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main {

    public static final Logger LOG = LoggerFactory.getLogger("genyo-bot");

    public static JDA JDA;

    public static Config CONFIG;
    public static Guild GENYO_GUILD;
    public static GitHubFetcher FETCHER;

    @Autowired
    private JDA jda;

    @PostConstruct
    public void init() {
        LOG.info("Starting Genyo bot...");

        CONFIG = new Config();
        FETCHER = new GitHubFetcher();

        JDA = this.jda;
        GENYO_GUILD = JDA.getGuildById(1526556880879751239L);

        CommandsRegister.registerCommands();
    }

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    public static TextChannel getChannel() {
        if (CONFIG.getChannel() == null) return JDA.getTextChannels().getFirst();
        return CONFIG.getChannel();
    }

}
