package dev.genyo.bot.commands;

import dev.genyo.bot.commands.helpers.BotCommand;
import dev.genyo.bot.utils.Utils;
import net.dv8tion.jda.api.components.container.Container;
import net.dv8tion.jda.api.components.mediagallery.MediaGallery;
import net.dv8tion.jda.api.components.mediagallery.MediaGalleryItem;
import net.dv8tion.jda.api.components.section.Section;
import net.dv8tion.jda.api.components.separator.Separator;
import net.dv8tion.jda.api.components.textdisplay.TextDisplay;
import net.dv8tion.jda.api.components.thumbnail.Thumbnail;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;

public class HelpCommand extends BotCommand {

    @Override
    public void run(SlashCommandInteractionEvent event) {
        Container container = Container.of(
                MediaGallery.of(MediaGalleryItem.fromFile(Utils.getResourceAsFileUpload("/genyobot.png"))),
                Section.of(
                    Thumbnail.fromFile(Utils.getResourceAsFileUpload("/genyo512.png")),
                    TextDisplay.of("# Genyo Bot"),
                    TextDisplay.of("Here you can find everything you've ever wanted to know ever.")
                ),
                Separator.createDivider(Separator.Spacing.SMALL),
                TextDisplay.of("## Purpose"),
                TextDisplay.of("Automatically sends a message whenever there's a new Genyo version available.\nYou can select the broadcast channel where that message will be sent."),
                Separator.createDivider(Separator.Spacing.SMALL),
                TextDisplay.of("## Commands"),
                TextDisplay.of("`/status` - Allows you to **toggle the bot**, and **manage the broadcast channel**."),
                TextDisplay.of("`/toggle` - Toggle the bot with a simple command."),
                Separator.createDivider(Separator.Spacing.SMALL),
                TextDisplay.of("professional genyo technology development"),
                TextDisplay.of("-# here is [bot github](https://github.com/GenyoDevelopment/genyo-bot)")
        ).withAccentColor(0xFFFFFF);

        event.replyComponents(container)
                .useComponentsV2()
                .setEphemeral(true)
                .queue();
    }
}
