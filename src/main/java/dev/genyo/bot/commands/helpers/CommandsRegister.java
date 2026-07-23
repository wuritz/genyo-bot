package dev.genyo.bot.commands.helpers;

import dev.genyo.bot.Main;
import net.dv8tion.jda.api.interactions.commands.build.Commands;

public class CommandsRegister {

    public static void registerCommands() {
        Main.JDA.updateCommands().addCommands(
                Commands.slash("help", "Displays every info there is to know."),
                Commands.slash("status", "Check if the automatic version broadcast is toggled."),
                Commands.slash("toggle", "Toggle the automatic release broadcast.")
        ).queue();

        Main.LOG.info("Commands have been registered!");
    }

}
