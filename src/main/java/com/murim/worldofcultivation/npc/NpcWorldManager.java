package com.murim.worldofcultivation.npc;

import com.murim.worldofcultivation.cultivation.CultivationRealm;
import com.murim.worldofcultivation.faction.Faction;
import com.murim.worldofcultivation.faction.FactionRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.*;

public class NpcWorldManager extends SavedData {
    private static final String DATA_NAME = "murim_npcs";
    private final Map<UUID, MurimNpcData> npcs = new HashMap<>();
    private final Random rng = new Random();

    public static NpcWorldManager get(ServerLevel level) {
        return level.getServer().overworld().getDataStorage().computeIfAbsent(
                new Factory<>(() -> createInitialWorld(level), NpcWorldManager::load),
                DATA_NAME
        );
    }

    private static NpcWorldManager createInitialWorld(ServerLevel level) {
        NpcWorldManager manager = new NpcWorldManager();
        FactionRegistry factions = FactionRegistry.get(level);

        String[] personalities = {"Justo", "Ambicioso", "Frio", "Recluso", "Sanguinario", "Estrategista"};
        String[] surnames = {"Lin", "Chen", "Zhang", "Mu", "Xiao", "Wang", "Li", "Gu", "Bai", "Ye"};
        String[] givenNames = {"Feng", "Tian", "Xue", "Hao", "Yan", "Qing", "Ming", "Jian", "Long", "Yu"};

        for (Faction faction : factions.getAll()) {
            MurimNpcData leader = new MurimNpcData(
                    UUID.randomUUID(),
                    surnames[manager.rng.nextInt(surnames.length)] + " " + givenNames[manager.rng.nextInt(givenNames.length)],
                    personalities[manager.rng.nextInt(personalities.length)],
                    faction.getId(),
                    NpcRank.SECT_LEADER,
                    CultivationRealm.NASCENT_SOUL,
                    180 + manager.rng.nextInt(150),
                    4.5
            );
            manager.npcs.put(leader.getId(), leader);
            faction.setLeaderId(leader.getId());

            for (int i = 0; i < 2; i++) {
                MurimNpcData elder = new MurimNpcData(
                        UUID.randomUUID(),
                        surnames[manager.rng.nextInt(surnames.length)] + " " + givenNames[manager.rng.nextInt(givenNames.length)],
                        personalities[manager.rng.nextInt(personalities.length)],
                        faction.getId(),
                        NpcRank.ELDER,
                        CultivationRealm.CORE_FORMATION,
                        90 + manager.rng.nextInt(100),
                        2.5
                );
                manager.npcs.put(elder.getId(), elder);
            }
        }
        manager.setDirty();
        return manager;
    }

    public void tickAllHours(ServerLevel level) {
        FactionRegistry factions = FactionRegistry.get(level);

        for (MurimNpcData npc : npcs.values()) {
            if (!npc.isAlive()) continue;

            npc.tickHour();

            if (!npc.isAlive() && npc.getRank() == NpcRank.SECT_LEADER && npc.getFactionId() != null) {
                promoteNextLeader(factions.getFaction(npc.getFactionId()));
            }

            if (rng.nextInt(20) == 0) {
                NpcGoal[] goals = NpcGoal.values();
                npc.setCurrentGoal(goals[rng.nextInt(goals.length)]);
            }
        }
        setDirty();
    }

    private void promoteNextLeader(Faction faction) {
        if (faction == null) return;
        npcs.values().stream()
                .filter(n -> n.isAlive() && faction.getId().equals(n.getFactionId()))
                .max(Comparator.comparingInt(n -> n.getRealm().ordinal()))
                .ifPresent(successor -> {
                    successor.setRank(NpcRank.SECT_LEADER);
                    faction.setLeaderId(successor.getId());
                });
    }

    public Collection<MurimNpcData> getAll() { return npcs.values(); }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        ListTag list = new ListTag();
        for (MurimNpcData npc : npcs.values()) {
            list.add(npc.save());
        }
        tag.put("npcs", list);
        return tag;
    }

    public static NpcWorldManager load(CompoundTag tag, HolderLookup.Provider registries) {
        NpcWorldManager manager = new NpcWorldManager();
        ListTag list = tag.getList("npcs", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            MurimNpcData npc = MurimNpcData.load(list.getCompound(i));
            manager.npcs.put(npc.getId(), npc);
        }
        return manager;
    }
}
