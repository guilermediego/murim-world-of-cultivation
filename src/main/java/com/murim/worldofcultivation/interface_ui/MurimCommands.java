package com.murim.worldofcultivation.interface_ui;

import com.mojang.brigadier.CommandDispatcher;
import com.murim.worldofcultivation.core.calendar.WorldCalendar;
import com.murim.worldofcultivation.core.persistence.MurimAttachments;
import com.murim.worldofcultivation.faction.Faction;
import com.murim.worldofcultivation.faction.FactionRegistry;
import com.murim.worldofcultivation.herb.HerbSpecies;
import com.murim.worldofcultivation.herb.HerbWorldManager;
import com.murim.worldofcultivation.npc.MurimNpcData;
import com.murim.worldofcultivation.npc.NpcWorldManager;
import com.murim.worldofcultivation.reincarnation.ReincarnationManager;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class MurimCommands {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("murim")
                .then(Commands.literal("status").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    var body = player.getData(MurimAttachments.BODY_DATA);
                    var soul = player.getData(MurimAttachments.SOUL_DATA);
                    var date = WorldCalendar.get(player.serverLevel()).getFormattedDate();

                    player.sendSystemMessage(Component.literal(String.format(
                            "§e=== MURIM STATUS ===§r\n" +
                            "Data: %s\n" +
                            "Reino: %s | Qi: %.1f / %.1f\n" +
                            "Raiz: %s (%s) | Constituicao: %s\n" +
                            "Eficiencia de Cultivo: %.2fx | Meridianos Bloqueados: %d\n" +
                            "Idade: %.1f / %d anos | Vidas Passadas: %d",
                            date,
                            body.getRealm().displayName, body.getCurrentQi(), body.getDantianCapacity(),
                            body.getRoot().getAffinity(), body.getRoot().getRarity(),
                            body.getConstitution().getType().displayName,
                            body.getCultivationEfficiency(), body.getBlockedMeridians(),
                            body.getAgeYears(), body.getMaxLongevityYears(), soul.getPastLives()
                    )));
                    return 1;
                }))
                .then(Commands.literal("meditate").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    var body = player.getData(MurimAttachments.BODY_DATA);
                    body.setMeditating(!body.isMeditating());
                    player.sendSystemMessage(Component.literal(
                            body.isMeditating() ? "§aVoce entrou em meditacao.§r" : "§cVoce interrompeu a meditacao. Progresso preservado.§r"
                    ));
                    return 1;
                }))
                .then(Commands.literal("breakthrough").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    var body = player.getData(MurimAttachments.BODY_DATA);
                    if (body.attemptBreakthrough()) {
                        player.sendSystemMessage(Component.literal("§6Breakthrough bem-sucedido! Novo reino: " + body.getRealm().displayName));
                    } else {
                        player.sendSystemMessage(Component.literal("§cQi insuficiente para o breakthrough."));
                    }
                    return 1;
                }))
                .then(Commands.literal("reincarnate").executes(ctx -> {
                    ReincarnationManager.triggerReincarnation(ctx.getSource().getPlayerOrException());
                    return 1;
                }))
                .then(Commands.literal("factions").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    FactionRegistry reg = FactionRegistry.get(player.serverLevel());
                    StringBuilder sb = new StringBuilder("§e=== SEITAS E ORGANIZACOES (SPAWN CENTRAL) ===§r\n");
                    for (Faction f : reg.getAll()) {
                        sb.append(String.format("• %s [%s] | Coord: (%d, %d) | Tesouro: %d\n",
                                f.getName(), f.getAlignment().displayName,
                                f.getTerritoryCenter().getX(), f.getTerritoryCenter().getZ(),
                                f.getSpiritStoneTreasury()));
                    }
                    player.sendSystemMessage(Component.literal(sb.toString()));
                    return 1;
                }))
                .then(Commands.literal("npcs").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    NpcWorldManager mgr = NpcWorldManager.get(player.serverLevel());
                    StringBuilder sb = new StringBuilder("§e=== NPCS DO MURIM (AMOSTRA) ===§r\n");
                    mgr.getAll().stream().filter(MurimNpcData::isAlive).limit(8).forEach(npc ->
                            sb.append(String.format("• %s (%s) | %s | Idade: %.0f | Acao: %s\n",
                                    npc.getName(), npc.getRank().displayName,
                                    npc.getRealm().displayName, npc.getAgeYears(),
                                    npc.getCurrentGoal().displayName))
                    );
                    player.sendSystemMessage(Component.literal(sb.toString()));
                    return 1;
                }))
                .then(Commands.literal("plant").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    var herb = HerbWorldManager.get(player.serverLevel()).plantHerb(
                            player.serverLevel(), HerbSpecies.SPIRIT_GRASS, player.blockPosition(), 1.5
                    );
                    player.sendSystemMessage(Component.literal(
                            "§aErva plantada: " + herb.getSpecies().displayName + " (Hora de nascimento: " + herb.getPlantedAtHour() + ")"
                    ));
                    return 1;
                }))
                .then(Commands.literal("herbs").executes(ctx -> {
                    ServerPlayer player = ctx.getSource().getPlayerOrException();
                    long now = WorldCalendar.get(player.serverLevel()).getTotalHours();
                    var mgr = HerbWorldManager.get(player.serverLevel());
                    StringBuilder sb = new StringBuilder("§e=== ERVAS ESPIRITUAIS NO MUNDO ===§r\n");
                    for (var herb : mgr.getAll()) {
                        sb.append(String.format("• %s | Idade Real: %.2f anos | Qualidade: %.2f\n",
                                herb.getSpecies().displayName, herb.getAgeYears(now), herb.getQualityScore(now)));
                    }
                    player.sendSystemMessage(Component.literal(sb.toString()));
                    return 1;
                }))
        );
    }
}
