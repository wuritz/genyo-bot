package dev.genyo.bot;

import dev.genyo.bot.commands.CommandsManager;
import dev.genyo.bot.commands.Ping;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.hooks.AnnotatedEventManager;
import net.dv8tion.jda.api.requests.GatewayIntent;

public class MainApp {

    private final String BOT_TOKEN;
    public JDA GLOBAL_API;

    public MainApp(String token) {
        BOT_TOKEN = token;
    }

    public void startBot() {
        GLOBAL_API = JDABuilder.createDefault(BOT_TOKEN)
                .enableIntents(GatewayIntent.MESSAGE_CONTENT)
                .setEventManager(new AnnotatedEventManager())
                .addEventListeners(new Ping())
                .build();

        CommandsManager commandsManager = new CommandsManager();
        commandsManager.init();

        System.out.println(BOT_TOKEN);
    }

}
