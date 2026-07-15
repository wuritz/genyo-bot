package dev.genyo.bot;

import io.github.cdimascio.dotenv.Dotenv;

public class Main {

    public static MainApp INSTANCE;

    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.load();
        String bot_token = dotenv.get("BOT_TOKEN");

        INSTANCE = new MainApp(bot_token);
        INSTANCE.startBot();
    }

}
