package dev.genyo.bot.commands;

import dev.genyo.bot.Main;
import dev.genyo.bot.commands.helpers.BotCommand;
import net.dv8tion.jda.api.components.MessageTopLevelComponent;
import net.dv8tion.jda.api.components.buttons.Button;
import net.dv8tion.jda.api.components.buttons.ButtonStyle;
import net.dv8tion.jda.api.components.container.Container;
import net.dv8tion.jda.api.components.container.ContainerChildComponent;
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
        event.getHook()
                .sendMessageComponents(assembleEmbed())
                .useComponentsV2()
                .queue();
    }

    public List<MessageTopLevelComponent> assembleEmbed() {
        return Arrays.asList(
                Container.of(
                        TextDisplay.of("# Genyo Bot Status"),
                        Separator.createDivider(Separator.Spacing.SMALL),
                        Section.of(
                                Button.of(
                                        ButtonStyle.PRIMARY,
                                        "toggle",
                                        "Toggle"
                                ),
                                TextDisplay.of("- " + getToggleMsg())
                        ),
                        Section.of(
                                Button.of(
                                        ButtonStyle.SECONDARY,
                                        "switch-ch",
                                        "Switch channel"
                                ),
                                TextDisplay.of("- " + getChannelMsg())
                        ),
                        Separator.createDivider(Separator.Spacing.SMALL),
                        TextDisplay.of("-# Bot status as of: " + TimeFormat.DATE_LONG.now())
                ).withAccentColor(0xFFFFFF)
        );
    }

    private String getToggleMsg() {
        if (Main.CONFIG.toggled) return "The bot is currently turned **ON** and receiving webhooks from GitHub.";
        else return  "The bot is currently turned **OFF**, not receiving webhooks.";
    }

    private String getChannelMsg() {
        if (Main.CONFIG.getChannel() != null) return "The selected broadcast channel is " + Main.CONFIG.getChannel().getAsMention();
        else return "No broadcast channel has been set up yet.";
    }
}
