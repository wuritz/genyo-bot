package dev.genyo.bot.commands;

import dev.genyo.bot.Main;
import dev.genyo.bot.commands.helpers.BotCommand;
import dev.genyo.bot.utils.Utils;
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
                                Thumbnail.fromUrl(Utils.genyo512_url),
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

        TextChannel channel = Main.getChannel();

        channel.sendMessage("@everyone").queue();
        channel.sendMessageComponents(components)
            .useComponentsV2()
            .queue();

        event.getHook()
                .sendMessage("The message has been sent!")
                .setEphemeral(true).queue();
    }
}
