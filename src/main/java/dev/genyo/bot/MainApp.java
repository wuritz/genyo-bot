package dev.genyo.bot;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;

public class MainApp {

    private final String BOT_TOKEN;

    public MainApp(String token) {
        BOT_TOKEN = token;
    }

    private void startBot() {
        JDA api = JDABuilder.createDefault(BOT_TOKEN).build();
        System.out.println(BOT_TOKEN);
    }

}
