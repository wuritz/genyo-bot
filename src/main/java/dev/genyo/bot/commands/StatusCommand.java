package dev.genyo.bot.commands;

import dev.genyo.bot.Main;
import dev.genyo.bot.commands.helpers.BotCommand;
import dev.genyo.bot.utils.Utils;
import net.dv8tion.jda.api.components.MessageTopLevelComponent;
import net.dv8tion.jda.api.components.buttons.Button;
import net.dv8tion.jda.api.components.buttons.ButtonStyle;
import net.dv8tion.jda.api.components.container.Container;
import net.dv8tion.jda.api.components.container.ContainerChildComponent;
import net.dv8tion.jda.api.components.mediagallery.MediaGallery;
import net.dv8tion.jda.api.components.mediagallery.MediaGalleryItem;
import net.dv8tion.jda.api.components.section.Section;
import net.dv8tion.jda.api.components.separator.Separator;
import net.dv8tion.jda.api.components.textdisplay.TextDisplay;
import net.dv8tion.jda.api.entities.MessageEmbed;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.utils.TimeFormat;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StatusCommand extends BotCommand {

    @Override
    public void run(SlashCommandInteractionEvent event) {
        event.replyComponents(assembleEmbed())
            .useComponentsV2()
            .setEphemeral(true)
            .queue();
    }

    public List<MessageTopLevelComponent> assembleEmbed() {
        return List.of(
                Container.of(
                        MediaGallery.of(MediaGalleryItem.fromFile(Utils.getResourceAsFileUpload("/botstatus.png"))),
                        TextDisplay.of("# Status"),
                        Separator.createDivider(Separator.Spacing.SMALL),
                        Section.of(
                                Button.of(
                                        Main.CONFIG.toggled ? ButtonStyle.SUCCESS : ButtonStyle.DANGER,
                                        "toggle",
                                        "Toggle"
                                ),
                                TextDisplay.of("- " + getToggleMsg())
                        ),
                        Section.of(
                                Button.of(
                                        ButtonStyle.PRIMARY,
                                        "switch-ch",
                                        "Switch channel"
                                ),
                                TextDisplay.of("- " + getChannelMsg())
                        ),
                        Separator.createDivider(Separator.Spacing.SMALL),
                        TextDisplay.of("-# Bot status as of: " + TimeFormat.DATE_LONG.now())
                ).withAccentColor(Main.CONFIG.toggled ? 0x2aeb37 : 0xe32020)
        );
    }

    private String getToggleMsg() {
        if (Main.CONFIG.toggled) return "The bot is currently turned **ON** and is receiving webhooks from GitHub.";
        else return  "The bot is currently turned **OFF**, not receiving any webhooks.";
    }

    private String getChannelMsg() {
        if (Main.CONFIG.getChannel() != null) return "The selected broadcast channel is " + Main.CONFIG.getChannel().getAsMention();
        else return "No broadcast channel has been set up yet.";
    }
}
