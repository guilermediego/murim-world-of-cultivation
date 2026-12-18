package com.murim.worldofcultivation.faction;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Faction {
    private final String id;
    private final String name;
    private final FactionAlignment alignment;
    private final boolean isMajorCentralSect;

    private final BlockPos territoryCenter;
    private final int territoryRadius;

    private int spiritStoneTreasury;
    private UUID leaderId;
    private final Map<String, Integer> diplomaticRelations = new HashMap<>();

    public Faction(String id, String name, FactionAlignment alignment, boolean isMajorCentralSect,
                   BlockPos territoryCenter, int territoryRadius, int initialTreasury) {
        this.id = id;
        this.name = name;
        this.alignment = alignment;
        this.isMajorCentralSect = isMajorCentralSect;
        this.territoryCenter = territoryCenter;
        this.territoryRadius = territoryRadius;
        this.spiritStoneTreasury = initialTreasury;
    }

    public boolean isInsideTerritory(BlockPos pos) {
        double dx = pos.getX() - territoryCenter.getX();
        double dz = pos.getZ() - territoryCenter.getZ();
        return (dx * dx + dz * dz) <= ((double) territoryRadius * territoryRadius);
    }

    public void adjustRelation(String otherFactionId, int delta) {
        int current = diplomaticRelations.getOrDefault(otherFactionId, 0);
        diplomaticRelations.put(otherFactionId, Math.max(-100, Math.min(100, current + delta)));
    }

    public int getRelation(String otherFactionId) {
        return diplomaticRelations.getOrDefault(otherFactionId, 0);
    }

    public boolean isAtWarWith(String otherFactionId) {
        return getRelation(otherFactionId) <= -60;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public FactionAlignment getAlignment() { return alignment; }
    public boolean isMajorCentralSect() { return isMajorCentralSect; }
    public BlockPos getTerritoryCenter() { return territoryCenter; }
    public int getTerritoryRadius() { return territoryRadius; }
    public int getSpiritStoneTreasury() { return spiritStoneTreasury; }
    public void addTreasury(int amount) { this.spiritStoneTreasury = Math.max(0, this.spiritStoneTreasury + amount); }
    public UUID getLeaderId() { return leaderId; }
    public void setLeaderId(UUID leaderId) { this.leaderId = leaderId; }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putString("id", id);
        tag.putString("name", name);
        tag.putString("alignment", alignment.name());
        tag.putBoolean("major", isMajorCentralSect);
        tag.putInt("cx", territoryCenter.getX());
        tag.putInt("cy", territoryCenter.getY());
        tag.putInt("cz", territoryCenter.getZ());
        tag.putInt("radius", territoryRadius);
        tag.putInt("treasury", spiritStoneTreasury);
        if (leaderId != null) tag.putUUID("leaderId", leaderId);

        CompoundTag relTag = new CompoundTag();
        diplomaticRelations.forEach(relTag::putInt);
        tag.put("relations", relTag);
        return tag;
    }

    public static Faction load(CompoundTag tag) {
        Faction faction = new Faction(
                tag.getString("id"),
                tag.getString("name"),
                FactionAlignment.valueOf(tag.getString("alignment")),
                tag.getBoolean("major"),
                new BlockPos(tag.getInt("cx"), tag.getInt("cy"), tag.getInt("cz")),
                tag.getInt("radius"),
                tag.getInt("treasury")
        );
        if (tag.hasUUID("leaderId")) faction.setLeaderId(tag.getUUID("leaderId"));
        CompoundTag relTag = tag.getCompound("relations");
        for (String key : relTag.getAllKeys()) {
            faction.diplomaticRelations.put(key, relTag.getInt(key));
        }
        return faction;
    }
}
