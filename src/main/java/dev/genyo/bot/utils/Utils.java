package dev.genyo.bot.utils;

import dev.genyo.bot.Main;
import dev.genyo.bot.commands.HelpCommand;
import jakarta.annotation.Nonnull;
import net.dv8tion.jda.api.components.MessageTopLevelComponent;
import net.dv8tion.jda.api.components.container.Container;
import net.dv8tion.jda.api.components.separator.Separator;
import net.dv8tion.jda.api.components.textdisplay.TextDisplay;
import net.dv8tion.jda.api.events.interaction.GenericInteractionCreateEvent;
import net.dv8tion.jda.api.events.interaction.component.GenericComponentInteractionCreateEvent;
import net.dv8tion.jda.api.interactions.InteractionHook;
import net.dv8tion.jda.api.utils.FileUpload;

import java.io.InputStream;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class Utils {

    /**
     * Copied from <a href="https://github.com/discord-jda/JDA/blob/master/src/examples/java/ComponentsV2Example.java#L259">one of the examples</a>
     * @param path
     * @return
     */
    @Nonnull
    public static FileUpload getResourceAsFileUpload(@Nonnull String path) {
        int lastSeparatorIndex = path.lastIndexOf('/');
        String fileName = path.substring(lastSeparatorIndex + 1);

        InputStream stream = HelpCommand.class.getResourceAsStream(path);
        if (stream == null) {
            throw new IllegalArgumentException("Could not find resource at: " + path);
        }

        return FileUpload.fromData(stream, fileName);
    }

    public static void sendDeletingMsg(String message, InteractionHook hook, boolean success) {
        List<MessageTopLevelComponent> components = List.of(
                Container.of(
                        TextDisplay.of(message),
                        Separator.createDivider(Separator.Spacing.SMALL),
                        TextDisplay.of("-# This message will be deleted in 5 seconds.")
                ).withAccentColor(success ? 0x2aeb37 : 0xe32020)
        );

        hook.sendMessageComponents(components)
            .setEphemeral(true)
            .useComponentsV2()
            .queue(msg -> msg.delete().queueAfter(5, TimeUnit.SECONDS));
    }



}
