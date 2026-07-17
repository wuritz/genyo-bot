package dev.genyo.bot;

import dev.genyo.bot.commands.ConfigCommand;
import dev.genyo.bot.commands.PostnewCommand;
import dev.genyo.bot.commands.ToggleCommand;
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
                new ToggleCommand().run(event);
                break;
            case "config":
                new ConfigCommand().run(event);
                break;
            case "postnew":
                new PostnewCommand().run(event);
                break;
        }
    }


}
