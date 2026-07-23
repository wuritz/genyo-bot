package dev.genyo.bot.listeners;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.genyo.bot.Main;
import dev.genyo.bot.commands.StatusCommand;
import jakarta.annotation.Nonnull;
import net.dv8tion.jda.api.entities.IMentionable;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.events.interaction.ModalInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.components.selections.EntitySelectInteraction;
import net.dv8tion.jda.api.interactions.modals.ModalMapping;

import java.util.concurrent.TimeUnit;

public class ModalListener extends ListenerAdapter {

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
        event.getHook().sendMessage("You've selected a new broadcast channel: " + channel.getAsMention())
                .setEphemeral(true).queue(msg -> msg.delete().queueAfter(5, TimeUnit.SECONDS));
    }
}