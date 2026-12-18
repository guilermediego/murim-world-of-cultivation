package com.murim.worldofcultivation.faction;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class FactionRegistry extends SavedData {
    private static final String DATA_NAME = "murim_factions";
    private final Map<String, Faction> factions = new HashMap<>();

    public static FactionRegistry get(ServerLevel level) {
        return level.getServer().overworld().getDataStorage().computeIfAbsent(
                new Factory<>(FactionRegistry::createDefault, FactionRegistry::load),
                DATA_NAME
        );
    }

    private static FactionRegistry createDefault() {
        FactionRegistry reg = new FactionRegistry();

        reg.register(new Faction("heavenly_sword", "Heavenly Sword Sect", FactionAlignment.ORTHODOX, true,
                new BlockPos(350, 80, -300), 180, 10000));
        reg.register(new Faction("azure_cloud", "Azure Cloud Sect", FactionAlignment.ORTHODOX, true,
                new BlockPos(-350, 95, -280), 170, 9500));
        reg.register(new Faction("mount_hua", "Mount Hua Sect", FactionAlignment.ORTHODOX, true,
                new BlockPos(0, 110, -520), 200, 11000));
        reg.register(new Faction("nine_heavens", "Nine Heavens Sect", FactionAlignment.ORTHODOX, true,
                new BlockPos(520, 90, 120), 185, 12000));

        reg.register(new Faction("blood_demon", "Blood Demon Sect", FactionAlignment.DEMONIC, true,
                new BlockPos(-450, 72, 420), 190, 10500));
        reg.register(new Faction("heavenly_demon", "Heavenly Demon Cult", FactionAlignment.DEMONIC, true,
                new BlockPos(0, 78, 560), 220, 13000));
        reg.register(new Faction("shadow_moon", "Shadow Moon Sect", FactionAlignment.DEMONIC, true,
                new BlockPos(410, 75, 450), 160, 8500));

        reg.register(new Faction("martial_alliance", "Martial Alliance", FactionAlignment.ALLIANCE, true,
                new BlockPos(0, 68, 0), 150, 15000));
        reg.register(new Faction("alchemy_association", "Alchemy Association", FactionAlignment.NEUTRAL, true,
                new BlockPos(-160, 70, -60), 90, 14000));
        reg.register(new Faction("merchant_alliance", "Merchant Alliance", FactionAlignment.NEUTRAL, true,
                new BlockPos(160, 68, 60), 110, 25000));

        reg.setMutualRelation("heavenly_sword", "blood_demon", -80);
        reg.setMutualRelation("mount_hua", "heavenly_demon", -90);
        reg.setMutualRelation("azure_cloud", "shadow_moon", -70);
        reg.setMutualRelation("heavenly_sword", "mount_hua", 60);
        reg.setMutualRelation("martial_alliance", "heavenly_sword", 75);

        reg.setDirty();
        return reg;
    }

    public void register(Faction faction) {
        factions.put(faction.getId(), faction);
        setDirty();
    }

    public void setMutualRelation(String idA, String idB, int value) {
        Faction a = factions.get(idA);
        Faction b = factions.get(idB);
        if (a != null && b != null) {
            a.adjustRelation(idB, value);
            b.adjustRelation(idA, value);
            setDirty();
        }
    }

    public Faction getFaction(String id) { return factions.get(id); }
    public Collection<Faction> getAll() { return factions.values(); }

    public Faction getFactionAt(BlockPos pos) {
        for (Faction faction : factions.values()) {
            if (faction.isInsideTerritory(pos)) return faction;
        }
        return null;
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        ListTag list = new ListTag();
        for (Faction faction : factions.values()) {
            list.add(faction.save());
        }
        tag.put("factions", list);
        return tag;
    }

    public static FactionRegistry load(CompoundTag tag, HolderLookup.Provider registries) {
        FactionRegistry reg = new FactionRegistry();
        ListTag list = tag.getList("factions", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            Faction f = Faction.load(list.getCompound(i));
            reg.factions.put(f.getId(), f);
        }
        return reg;
    }
}
