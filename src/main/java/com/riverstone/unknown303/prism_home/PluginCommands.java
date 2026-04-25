package com.riverstone.unknown303.prism_home;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.entity.Player;

public class PluginCommands {
    public static final LiteralCommandNode<CommandSourceStack> HOME_COMMAND = Commands.literal("home")
            .then(Commands.literal("set").executes(PluginCommands::setHome))
            .executes(PluginCommands::tpToHome)
            .build();
    public static final LiteralCommandNode<CommandSourceStack> SPAWN_COMMAND = Commands.literal("spawn")
            .executes(PluginCommands::tpToSpawn)
            .build();
    public static final LiteralCommandNode<CommandSourceStack> SET_SPAWN_COMMAND = Commands.literal("setspawn")
            .requires(sender -> sender.getExecutor() instanceof Player && (sender.getSender().isOp() || sender.getSender().hasPermission("prism.developer")))
            .executes(PluginCommands::setSpawn)
            .build();

    private static int tpToHome(CommandContext<CommandSourceStack> context) {

    }

    private static int setHome(CommandContext<CommandSourceStack> context) {

    }

    private static int tpToSpawn(CommandContext<CommandSourceStack> context) {

    }

    private static int setSpawn(CommandContext<CommandSourceStack> context) {

    }
}
