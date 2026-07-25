package dev.genyo.bot.commands.status;

import dev.genyo.bot.Main;
import dev.genyo.bot.utils.Utils;
import jakarta.annotation.Nonnull;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.events.interaction.ModalInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.modals.ModalMapping;

public class StatusModalListener extends ListenerAdapter {

    @Override
    public void onModalInteraction(@Nonnull ModalInteractionEvent event) {
        if (!event.getModalId().equals("switch-ch-modal")) return;

        ModalMapping mapping = event.getValue("channel");
        if (mapping == null) return;

        long channelId = mapping.getAsLongList().getFirst();
        TextChannel channel = event.getJDA().getTextChannelById(channelId);

        if (channel == null) {
            event.reply("Couldn't resolve that channel.").setEphemeral(true).queue();
            return;
        }

        Main.CONFIG.setChannel(channel.getIdLong());

        event.editComponents(new StatusCommand().assembleEmbed()).useComponentsV2().queue();
        Utils.sendDeletingMsg(
                "You've selected a new broadcast channel: " + channel.getAsMention(),
                event.getHook(),
                true
        );
    }
}