package dev.genyo.bot.abstracts;

import dev.genyo.bot.Main;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.SubscribeEvent;

public abstract class Command {

    public final String name;
    public final String description;
    public final JDA jda = Main.INSTANCE.GLOBAL_API;

    public Command(String name, String description) {
        this.name = name;
        this.description = description;
    }

    @SubscribeEvent
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        System.out.println("asdasdasdasdasdasd");
        if (event.getName().equals(name)) {
            onCommand(event);
        }
    }

    /**
     * Void for when the command is called. Unique to every command.
     * @param event
     */
    public abstract void onCommand(SlashCommandInteractionEvent event);

    /**
     * Register the command with the provided jda.
     */
    public abstract void registerCommand();

}
