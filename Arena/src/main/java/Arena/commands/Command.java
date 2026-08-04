package Arena.commands;

import Arena.Arena;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.interactions.commands.build.CommandData;

import java.util.List;

public interface Command {

    List<CommandData> getCommandDataList();

    void execute(SlashCommandInteractionEvent event);

    default boolean hasPermission(SlashCommandInteractionEvent event, Arena bot) {
        return true;
    }
}