package dev.genyo.bot.commands;

import dev.genyo.bot.Main;
import dev.genyo.bot.commands.helpers.BotCommand;
import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.components.MessageTopLevelComponent;
import net.dv8tion.jda.api.components.actionrow.ActionRow;
import net.dv8tion.jda.api.components.buttons.Button;
import net.dv8tion.jda.api.components.buttons.ButtonStyle;
import net.dv8tion.jda.api.components.container.Container;
import net.dv8tion.jda.api.components.section.Section;
import net.dv8tion.jda.api.components.separator.Separator;
import net.dv8tion.jda.api.components.textdisplay.TextDisplay;
import net.dv8tion.jda.api.components.thumbnail.Thumbnail;
import net.dv8tion.jda.api.entities.MessageEmbed;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

import java.awt.*;
import java.util.*;
import java.util.List;

public class PostnewCommand extends BotCommand {

    @Override
    public void run(SlashCommandInteractionEvent event) {
        String latestBody = Main.FETCHER.getLatestBody();

        Random r = new Random();

        List<MessageTopLevelComponent> components = Arrays.asList(
                Container.of(
                        TextDisplay.of("A new Genyo release has been posted!"),
                        Separator.createDivider(Separator.Spacing.SMALL),
                        Section.of(
                                Thumbnail.fromUrl("https://github.com/wuritz/genyo-addon/blob/master/src/main/resources/assets/genyo/genyo512.png?raw=true"),
                                TextDisplay.of(latestBody)
                        ),
                        ActionRow.of(
                                Button.of(
                                        ButtonStyle.LINK,
                                        Main.FETCHER.getLatestReleaseUrl(),
                                        "GitHub Release"
                                ),
                                Button.of(
                                        ButtonStyle.LINK,
                                        Main.FETCHER.getLatestJar(),
                                        "Download the .jar file"
                                )
                        )
                ).withAccentColor(new Color(r.nextInt(255), r.nextInt(255), r.nextInt(255)))
        );

        if (Main.CONFIG.getChannel() == null) event.getHook().sendMessage("Set up a channel first.").queue();
        TextChannel channel = Main.CONFIG.getChannel();

        channel.sendMessage("@everyone").queue();
        channel.sendMessageComponents(components)
            .useComponentsV2()
            .queue();

        event.getHook()
                .sendMessage("The message has been sent!")
                .setEphemeral(true).queue();
    }
}
