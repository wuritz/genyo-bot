package dev.genyo.bot.utils;

import dev.genyo.bot.commands.HelpCommand;
import jakarta.annotation.Nonnull;
import net.dv8tion.jda.api.utils.FileUpload;

import java.io.InputStream;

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

}
