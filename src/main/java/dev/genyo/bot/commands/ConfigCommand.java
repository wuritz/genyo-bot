package dev.genyo.bot.commands;

import dev.genyo.bot.Main;
import dev.genyo.bot.commands.helpers.BotCommand;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

public class ConfigCommand extends BotCommand {

    @Override
    public void run(SlashCommandInteractionEvent event) {
        if (event.getOption("broadcast_channel") == null) {
            event.getHook().sendMessage("No options specified.").queue();
            return;
        }

        TextChannel textChannel = event.getOption("broadcast_channel").getAsChannel().asTextChannel();
        if (textChannel == null) {
            event.getHook().sendMessage("Couldn't get the provided channel.").queue();
            return;
        }

        if (Main.CONFIG.getChannel() != null &&
                Main.CONFIG.getChannel().getId().equals(textChannel.getId())) {
            event.getHook().sendMessage("The provided text channel is already the selected channel!").queue();
            return;
        }

        Main.CONFIG.setChannel(textChannel.getIdLong());

        event.getHook().sendMessage("Channel has been modified! The new channel is " + textChannel.getName()).queue();
    }
}
