package dev.genyo.bot.commands.status;

import dev.genyo.bot.Main;
import dev.genyo.bot.utils.Utils;
import net.dv8tion.jda.api.components.label.Label;
import net.dv8tion.jda.api.components.selections.EntitySelectMenu;
import net.dv8tion.jda.api.entities.channel.ChannelType;
import net.dv8tion.jda.api.events.interaction.component.ButtonInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.modals.Modal;
import org.jetbrains.annotations.NotNull;

public class StatusButtonListener extends ListenerAdapter {

    @Override
    public void onButtonInteraction(@NotNull ButtonInteractionEvent event) {
        switch (event.getComponentId()) {
            case "toggle":
                Main.CONFIG.toggle();
                event.editComponents(new StatusCommand().assembleEmbed()).useComponentsV2().queue();

                Utils.sendDeletingMsg(
                        "Toggled the bot **" + (Main.CONFIG.toggled ? "ON" : "OFF") + "**.",
                        event.getHook(),
                        true);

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
