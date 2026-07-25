package dev.genyo.bot.commands.helpers;

import dev.genyo.bot.Main;
import dev.genyo.bot.commands.HelpCommand;
import dev.genyo.bot.commands.status.StatusCommand;
import dev.genyo.bot.commands.ToggleCommand;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class CommandListener extends ListenerAdapter {

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        if (event.getMember() != null)
            Main.LOG.info("[CommandListener] /{} was ran by: {}", event.getName(), event.getMember().getEffectiveName());

        switch (event.getName()) {
            case "help" -> new HelpCommand().run(event);
            case "status" -> new StatusCommand().run(event);
            case "toggle" -> new ToggleCommand().run(event);
        }
    }

    /*

    This was only used to delete duplicate commands, but I'll leave it here in case I need it again.

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        if (event.getAuthor().isBot()) return;

        if (event.getMessage().getContentRaw().startsWith("!fasz")) {
            event.getJDA().retrieveCommands().queue(commands -> {
                for (Command command : commands) {
                    command.delete().queue();
                    Main.LOG.info("Deleted JDA command " + command.getName());
                }
            });

            Main.GENYO_GUILD.retrieveCommands().queue(commands -> {
                for (Command command : commands) {
                    command.delete().queue();
                    Main.LOG.info("Deleted guild command " + command.getName());
                }
            });
        }
    }
    */
}
