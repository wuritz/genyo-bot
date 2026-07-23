package dev.genyo.bot.listeners;

import dev.genyo.bot.Main;
import dev.genyo.bot.commands.StatusCommand;
import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.components.label.Label;
import net.dv8tion.jda.api.components.selections.EntitySelectMenu;
import net.dv8tion.jda.api.entities.channel.ChannelType;
import net.dv8tion.jda.api.events.interaction.component.ButtonInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.modals.Modal;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.util.concurrent.TimeUnit;

public class ButtonListener extends ListenerAdapter {

    @Override
    public void onButtonInteraction(@NotNull ButtonInteractionEvent event) {
        switch (event.getComponentId()) {
            case "toggle":
                Main.CONFIG.toggle();
                event.editComponents(new StatusCommand().assembleEmbed()).useComponentsV2().queue();

                event.getHook().sendMessage("Toggled the bot **" + (Main.CONFIG.toggled ? "ON": "OFF") + "**.")
                        .setEphemeral(true)
                        .queue(msg -> msg.delete().queueAfter(5, TimeUnit.SECONDS));
                break;
            case "switch-ch":
                channelSwitcherModal(event);
                break;
        }
    }

    private void channelSwitcherModal(ButtonInteractionEvent event) {
        EntitySelectMenu menu = EntitySelectMenu.create("channel", EntitySelectMenu.SelectTarget.CHANNEL)
                .setChannelTypes(ChannelType.TEXT, ChannelType.NEWS, ChannelType.FORUM, ChannelType.GUILD_PUBLIC_THREAD, ChannelType.GUILD_NEWS_THREAD)
                .setMaxValues(1)
                .setPlaceholder("Select one channel")
                .build();

        Modal modal = Modal.create("switch-ch-modal", "Switch broadcast channel")
                .addComponents(Label.of("New channel:", menu))
                .build();

        event.replyModal(modal).queue();
    }

}
