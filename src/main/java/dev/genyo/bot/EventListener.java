package dev.genyo.bot;

import dev.genyo.bot.commands.ConfigCommand;
import dev.genyo.bot.commands.ToggleCommand;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class EventListener extends ListenerAdapter {

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        event.deferReply().queue();

        switch (event.getName()) {
            case "help":
                event.getHook().sendMessage("Fasz").queue();
                break;
            case "status":
                event.getHook().sendMessage(Main.CONFIG.sendStatusMessage()).queue();
                break;
            case "toggle":
                ToggleCommand.runToggleCommand(event);
                break;
            case "config":
                ConfigCommand.runConfigCommand(event);
                break;
        }
    }


}
