package dev.genyo.bot.commands.utility;

import dev.genyo.bot.Main;
import dev.genyo.bot.abstracts.Command;
import net.dv8tion.jda.api.events.guild.GuildJoinEvent;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.SubscribeEvent;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.Commands;

public class ConfigJoin extends Command {

    public ConfigJoin() {
        super("configjoin", "Configure the join listener");
    }

    @Override
    public void onCommand(SlashCommandInteractionEvent event) {
        System.out.println("asdasdasdas");
        event.deferReply().queue();

        String tag = event.getOption("channel").getAsString();
        if (!tag.isEmpty()) event.getHook().sendMessage(tag).queue();
    }

    @Override
    public void registerCommand() {
        jda.updateCommands().addCommands(
                Commands.slash(name, description)
                        .addOption(OptionType.CHANNEL, "channel", "Select the channel")
                        .addOption(OptionType.BOOLEAN, "enable", "Toggle this function")
        ).queue();
    }

    @SubscribeEvent
    public void onGuildJoin(GuildJoinEvent event) {
        System.out.println("Joined guild " + event.getGuild().getName());
    }
}
