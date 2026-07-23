package dev.genyo.bot.listeners;

import dev.genyo.bot.Main;
import dev.genyo.bot.commands.ConfigCommand;
import dev.genyo.bot.commands.PostnewCommand;
import dev.genyo.bot.commands.StatusCommand;
import dev.genyo.bot.commands.ToggleCommand;
import net.dv8tion.jda.api.components.label.Label;
import net.dv8tion.jda.api.components.selections.EntitySelectMenu;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.events.interaction.component.ButtonInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.modals.Modal;
import org.jetbrains.annotations.NotNull;

public class EventListener extends ListenerAdapter {

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        event.deferReply().queue();

        switch (event.getName()) {
            case "help" -> event.getHook().sendMessage("Fasz").queue();
            case "status" -> new StatusCommand().run(event);
            case "toggle" -> new ToggleCommand().run(event);
            case "config" -> new ConfigCommand().run(event);
            case "postnew" -> new PostnewCommand().run(event);
        }
    }

}
