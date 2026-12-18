package com.murim.worldofcultivation.reincarnation;

import net.minecraft.nbt.CompoundTag;

import java.util.HashMap;
import java.util.Map;

public class SoulData {
    // Maestria preservada entre reencarnacoes (Apprentice -> Familiar -> Expert -> Master)
    private final Map<String, Integer> techniqueMastery = new HashMap<>();
    private int pastLives = 0;

    public void addPastLife() { this.pastLives++; }
    public int getPastLives() { return pastLives; }

    public void setTechniqueMastery(String techniqueId, int masteryPoints) {
        techniqueMastery.put(techniqueId, masteryPoints);
    }

    public int getTechniqueMastery(String techniqueId) {
        return techniqueMastery.getOrDefault(techniqueId, 0);
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("pastLives", pastLives);
        CompoundTag masteryTag = new CompoundTag();
        techniqueMastery.forEach(masteryTag::putInt);
        tag.put("techniqueMastery", masteryTag);
        return tag;
    }

    public static SoulData load(CompoundTag tag) {
        SoulData soul = new SoulData();
        soul.pastLives = tag.getInt("pastLives");
        CompoundTag masteryTag = tag.getCompound("techniqueMastery");
        for (String key : masteryTag.getAllKeys()) {
            soul.techniqueMastery.put(key, masteryTag.getInt(key));
        }
        return soul;
    }
}
