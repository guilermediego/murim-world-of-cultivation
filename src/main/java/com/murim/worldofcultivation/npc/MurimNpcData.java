package com.murim.worldofcultivation.npc;

import com.murim.worldofcultivation.cultivation.CultivationRealm;
import net.minecraft.nbt.CompoundTag;

import java.util.UUID;

public class MurimNpcData {
    private final UUID id;
    private final String name;
    private final String personality;
    private String factionId;
    private NpcRank rank;
    private NpcGoal currentGoal;

    private long ageHours;
    private CultivationRealm realm;
    private double currentQi;
    private double cultivationSpeed;
    private boolean alive = true;

    public MurimNpcData(UUID id, String name, String personality, String factionId, NpcRank rank,
                        CultivationRealm realm, long initialAgeYears, double cultivationSpeed) {
        this.id = id;
        this.name = name;
        this.personality = personality;
        this.factionId = factionId;
        this.rank = rank;
        this.realm = realm;
        this.ageHours = initialAgeYears * 24L * 30L * 12L;
        this.cultivationSpeed = cultivationSpeed;
        this.currentGoal = NpcGoal.CULTIVATING;
    }

    public double getAgeYears() {
        return ageHours / (24.0 * 30.0 * 12.0);
    }

    public void tickHour() {
        if (!alive) return;

        this.ageHours += 1;

        if (getAgeYears() >= realm.baseLongevityYears) {
            this.alive = false;
            return;
        }

        if (currentGoal == NpcGoal.CULTIVATING || currentGoal == NpcGoal.TRAINING) {
            double multiplier = (currentGoal == NpcGoal.CULTIVATING) ? 1.0 : 0.45;
            this.currentQi += cultivationSpeed * multiplier;

            if (this.currentQi >= realm.requiredQi && realm != CultivationRealm.IMMORTAL_ASCENSION) {
                this.currentQi = 0;
                this.realm = realm.next();
            }
        }
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getPersonality() { return personality; }
    public String getFactionId() { return factionId; }
    public void setFactionId(String factionId) { this.factionId = factionId; }
    public NpcRank getRank() { return rank; }
    public void setRank(NpcRank rank) { this.rank = rank; }
    public NpcGoal getCurrentGoal() { return currentGoal; }
    public void setCurrentGoal(NpcGoal currentGoal) { this.currentGoal = currentGoal; }
    public CultivationRealm getRealm() { return realm; }
    public double getCurrentQi() { return currentQi; }
    public boolean isAlive() { return alive; }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("id", id);
        tag.putString("name", name);
        tag.putString("personality", personality);
        if (factionId != null) tag.putString("factionId", factionId);
        tag.putString("rank", rank.name());
        tag.putString("goal", currentGoal.name());
        tag.putLong("ageHours", ageHours);
        tag.putString("realm", realm.name());
        tag.putDouble("currentQi", currentQi);
        tag.putDouble("cultivationSpeed", cultivationSpeed);
        tag.putBoolean("alive", alive);
        return tag;
    }

    public static MurimNpcData load(CompoundTag tag) {
        MurimNpcData npc = new MurimNpcData(
                tag.getUUID("id"),
                tag.getString("name"),
                tag.getString("personality"),
                tag.contains("factionId") ? tag.getString("factionId") : null,
                NpcRank.valueOf(tag.getString("rank")),
                CultivationRealm.valueOf(tag.getString("realm")),
                0,
                tag.getDouble("cultivationSpeed")
        );
        npc.ageHours = tag.getLong("ageHours");
        npc.currentQi = tag.getDouble("currentQi");
        npc.currentGoal = NpcGoal.valueOf(tag.getString("goal"));
        npc.alive = tag.getBoolean("alive");
        return npc;
    }
}
