package dev.genyo.bot.commands;

import dev.genyo.bot.Main;
import dev.genyo.bot.commands.helpers.BotCommand;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

public class ToggleCommand extends BotCommand {

    @Override
    public void run(SlashCommandInteractionEvent event) {
        Main.CONFIG.toggle();
        event.reply("The bot has been turned **" + (Main.CONFIG.toggled ? "ON" : "OFF") + "**.")
            .setEphemeral(true)
            .queue();
    }
}
