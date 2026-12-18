package com.murim.worldofcultivation;

import com.murim.worldofcultivation.combat.CombatManager;
import com.murim.worldofcultivation.core.calendar.WorldCalendar;
import com.murim.worldofcultivation.core.persistence.MurimAttachments;
import com.murim.worldofcultivation.interface_ui.MurimCommands;
import com.murim.worldofcultivation.npc.NpcWorldManager;
import com.murim.worldofcultivation.reincarnation.ReincarnationManager;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

@Mod(MurimMod.MOD_ID)
public class MurimMod {
    public static final String MOD_ID = "murim";

    public MurimMod(IEventBus modEventBus) {
        MurimAttachments.ATTACHMENT_TYPES.register(modEventBus);

        NeoForge.EVENT_BUS.addListener(this::onServerTick);
        NeoForge.EVENT_BUS.addListener(this::onRegisterCommands);
    }

    private void onServerTick(ServerTickEvent.Post event) {
        CombatManager.tickAll();

        var server = event.getServer();
        var overworld = server.overworld();
        long gameTime = overworld.getGameTime();

        WorldCalendar calendar = WorldCalendar.get(overworld);
        calendar.tick(gameTime);

        if (gameTime % WorldCalendar.TICKS_PER_HOUR == 0) {
            NpcWorldManager.get(overworld).tickAllHours(overworld);
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                var body = player.getData(MurimAttachments.BODY_DATA);
                body.addAgeHours(1);
                if (body.isMeditating()) {
                    body.meditate(1, 1.5);
                }
                ReincarnationManager.checkLongevityAndReincarnate(player);
            }
        }
    }

    private void onRegisterCommands(RegisterCommandsEvent event) {
        MurimCommands.register(event.getDispatcher());
    }
}
