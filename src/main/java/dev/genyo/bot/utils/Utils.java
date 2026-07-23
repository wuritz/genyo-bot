package dev.genyo.bot.utils;

import dev.genyo.bot.commands.HelpCommand;
import jakarta.annotation.Nonnull;
import net.dv8tion.jda.api.utils.FileUpload;

import java.io.InputStream;

public class Utils {

    public static final String genyo512_url = "https://github.com/wuritz/genyo-addon/blob/master/src/main/resources/assets/genyo/genyo512.png?raw=true";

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
