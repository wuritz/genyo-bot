package dev.genyo.bot.commands.helpers;

import dev.genyo.bot.Main;
import net.dv8tion.jda.api.interactions.InteractionContextType;
import net.dv8tion.jda.api.interactions.commands.DefaultMemberPermissions;
import net.dv8tion.jda.api.interactions.commands.build.Commands;

public class CommandsRegister {

    public static void registerCommands() {
        Main.JDA.updateCommands().addCommands(
                Commands.slash("help", "Displays every info there is to know.")
                        .setContexts(InteractionContextType.GUILD),
                Commands.slash("status", "Check if the automatic version broadcast is toggled.")
                        .setContexts(InteractionContextType.GUILD)
                        .setDefaultPermissions(DefaultMemberPermissions.DISABLED),
                Commands.slash("toggle", "Toggle the automatic release broadcast.")
                        .setContexts(InteractionContextType.GUILD)
                        .setDefaultPermissions(DefaultMemberPermissions.DISABLED)
        ).queue();

        Main.LOG.info("Commands have been registered!");
    }

}
