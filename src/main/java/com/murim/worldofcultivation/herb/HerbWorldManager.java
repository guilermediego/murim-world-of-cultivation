package com.murim.worldofcultivation.herb;

import com.murim.worldofcultivation.core.calendar.WorldCalendar;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.*;

public class HerbWorldManager extends SavedData {
    private static final String DATA_NAME = "murim_spiritual_herbs";
    private final Map<UUID, SpiritualHerbData> herbs = new HashMap<>();

    public static HerbWorldManager get(ServerLevel level) {
        return level.getServer().overworld().getDataStorage().computeIfAbsent(
                new Factory<>(HerbWorldManager::new, HerbWorldManager::load),
                DATA_NAME
        );
    }

    public SpiritualHerbData plantHerb(ServerLevel level, HerbSpecies species, BlockPos pos, double soilQi) {
        long currentHour = WorldCalendar.get(level).getTotalHours();
        SpiritualHerbData herb = new SpiritualHerbData(UUID.randomUUID(), species, pos, currentHour, soilQi);
        herbs.put(herb.getId(), herb);
        setDirty();
        return herb;
    }

    public SpiritualHerbData harvest(UUID herbId) {
        SpiritualHerbData removed = herbs.remove(herbId);
        if (removed != null) setDirty();
        return removed;
    }

    public Collection<SpiritualHerbData> getAll() { return herbs.values(); }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        ListTag list = new ListTag();
        for (SpiritualHerbData herb : herbs.values()) {
            list.add(herb.save());
        }
        tag.put("herbs", list);
        return tag;
    }

    public static HerbWorldManager load(CompoundTag tag, HolderLookup.Provider registries) {
        HerbWorldManager mgr = new HerbWorldManager();
        ListTag list = tag.getList("herbs", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            SpiritualHerbData herb = SpiritualHerbData.load(list.getCompound(i));
            mgr.herbs.put(herb.getId(), herb);
        }
        return mgr;
    }
}
