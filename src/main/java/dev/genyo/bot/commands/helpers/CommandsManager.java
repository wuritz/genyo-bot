package dev.genyo.bot.commands.helpers;

import dev.genyo.bot.Main;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.Commands;

public class CommandsManager {

    public static void registerCommands() {
        Main.JDA.updateCommands().addCommands(
                Commands.slash("help", "Displays every info there is to know."),
                Commands.slash("status", "Check if the automatic version broadcast is toggled."),
                Commands.slash("config", "Change the bot's config.")
                    .addOption(OptionType.CHANNEL, "broadcast_channel", "Set the broadcast channel for new releases."),
                Commands.slash("toggle", "Toggle the automatic release broadcast."),
                Commands.slash("postnew", "Posts the newest release from GitHub.")
        ).queue();

        Main.LOG.info("Commands have been registered!");
    }

}
