package dev.genyo.bot.core;

import dev.genyo.bot.Main;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;

public class Config {

    private TextChannel CHANNEL;
    public volatile boolean toggled = true;

    public Config() {}

    public TextChannel getChannel() {
        return CHANNEL;
    }

    public void setChannel(long newId) {
        this.CHANNEL = Main.JDA.getTextChannelById(newId);
    }

    public void toggle() {
        synchronized(this) {
            toggled = !toggled;
        }
    }

}
