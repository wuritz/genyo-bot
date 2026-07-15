package dev.genyo.bot.commands;

import dev.genyo.bot.Main;
import dev.genyo.bot.abstracts.Command;
import dev.genyo.bot.commands.utility.ConfigJoin;

import java.util.ArrayList;
import java.util.List;

public class CommandsManager {

    public final List<Command> commands = new ArrayList<>();

    public void init() {
        addCommands();

        registerCommands();

        Main.INSTANCE.GLOBAL_API.addEventListener(commands);
    }

    private void addCommands() {
        commands.add(new ConfigJoin());
    }

    private void registerCommands() {
        for (Command command : commands) {
            command.registerCommand();
        }
    }

}
