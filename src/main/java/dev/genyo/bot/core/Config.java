package dev.genyo.bot.core;

import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;

public class Config {

    private TextChannel CHANNEL;
    public volatile boolean toggled = true;

    public Config() {

    }

    public TextChannel getChannel() {
        return CHANNEL;
    }

    public void setChannel(TextChannel CHANNEL) {
        this.CHANNEL = CHANNEL;
    }

    public void toggle() {
        synchronized(this) {
            toggled = !toggled;
        }
    }

    public String sendStatusMessage() {
        if (toggled) return "The bot is currently toggled **ON**.";
        else return "The bot is currently toggled **OFF**.";
    }

}
