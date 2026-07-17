package dev.genyo.bot.commands.helpers;

import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

public abstract class BotCommand {

    public abstract void run(SlashCommandInteractionEvent event);

}
