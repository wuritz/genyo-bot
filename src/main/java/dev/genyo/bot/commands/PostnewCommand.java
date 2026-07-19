package dev.genyo.bot.commands;

import dev.genyo.bot.Main;
import dev.genyo.bot.commands.helpers.BotCommand;
import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.components.actionrow.ActionRow;
import net.dv8tion.jda.api.components.buttons.Button;
import net.dv8tion.jda.api.entities.MessageEmbed;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

import java.awt.*;
import java.util.Random;

public class PostnewCommand extends BotCommand {

    @Override
    public void run(SlashCommandInteractionEvent event) {
        String latestBody = Main.FETCHER.getLatestBody();

        Random r = new Random();
        MessageEmbed embed = new EmbedBuilder()
                .setColor(new Color(r.nextInt(255), r.nextInt(255), r.nextInt(255)))
                .setDescription(latestBody)
                .setThumbnail("https://github.com/wuritz/genyo-addon/blob/master/src/main/resources/assets/genyo/genyo512.png?raw=true")
                .build();

        if (Main.CONFIG.getChannel() == null) event.getHook().sendMessage("Set up a channel first.").queue();
        TextChannel channel = Main.CONFIG.getChannel();

        channel.sendMessage("@everyone\nNew Genyo release!").queue();
        channel.sendMessageEmbeds(embed)
                .addComponents(ActionRow.of(
                        Button.link(Main.FETCHER.getLatestJar(), "Download the .jar"),
                        Button.link(Main.FETCHER.getLatestReleaseUrl(), "Release")
                )).queue();
        event.getHook()
                .sendMessage("The message has been sent!")
                .setEphemeral(true).queue();
    }
}
