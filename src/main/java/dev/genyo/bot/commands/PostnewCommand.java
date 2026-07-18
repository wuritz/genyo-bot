package dev.genyo.bot.commands;

import dev.genyo.bot.Main;
import dev.genyo.bot.commands.helpers.BotCommand;
import dev.genyo.bot.network.GitHubFetcher;
import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.MessageEmbed;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

import java.awt.*;

public class PostnewCommand extends BotCommand {

    @Override
    public void run(SlashCommandInteractionEvent event) {
        String latestBody = GitHubFetcher.getLatestBody();

        MessageEmbed embed = new EmbedBuilder()
                .setColor(new Color(82, 255, 128))
                .setDescription(latestBody)
                .setThumbnail("https://github.com/wuritz/genyo-addon/blob/master/src/main/resources/assets/genyo/genyo512.png?raw=true")
                .build();

        if (Main.CONFIG.getChannel() != null) {
            TextChannel channel = Main.CONFIG.getChannel();

            channel.sendMessage("@everyone A new Genyo release has been posted!").queue();
            channel.sendMessageEmbeds(embed).queue();
            event.getHook().sendMessage("Hellye").queue();
        }

        else event.getHook().sendMessage("Set up a channel first.").queue();
    }
}
