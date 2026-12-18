package com.murim.worldofcultivation.reincarnation;

import com.murim.worldofcultivation.cultivation.Constitution;
import com.murim.worldofcultivation.cultivation.CultivationRealm;
import com.murim.worldofcultivation.cultivation.SpiritualRoot;
import net.minecraft.nbt.CompoundTag;

import java.util.Random;

public class BodyData {
    private long ageHours = 0;
    private CultivationRealm realm = CultivationRealm.MORTAL;
    private double currentQi = 0;
    private double dantianCapacity = 100;
    private int blockedMeridians = 8;
    private boolean isMeditating = false;

    private SpiritualRoot root;
    private Constitution constitution;

    public BodyData() {
        rollNewBodyTraits();
    }

    public final void rollNewBodyTraits() {
        Random rng = new Random();
        SpiritualRoot.Affinity[] affinities = SpiritualRoot.Affinity.values();
        SpiritualRoot.Affinity chosenAff = affinities[rng.nextInt(affinities.length)];

        int roll = rng.nextInt(100);
        SpiritualRoot.Rarity rarity;
        double rootMult;
        if (roll < 55) { rarity = SpiritualRoot.Rarity.COMMON; rootMult = 1.0; }
        else if (roll < 80) { rarity = SpiritualRoot.Rarity.UNCOMMON; rootMult = 1.5; }
        else if (roll < 93) { rarity = SpiritualRoot.Rarity.RARE; rootMult = 2.0; }
        else if (roll < 98) { rarity = SpiritualRoot.Rarity.EPIC; rootMult = 3.5; }
        else { rarity = SpiritualRoot.Rarity.LEGENDARY; rootMult = 5.0; }

        this.root = new SpiritualRoot(chosenAff, rarity, rootMult);

        int bodyRoll = rng.nextInt(100);
        if (bodyRoll < 85) {
            this.constitution = new Constitution(Constitution.Type.MORTAL_BODY);
        } else if (bodyRoll < 90) {
            this.constitution = new Constitution(Constitution.Type.PURE_YIN_BODY);
        } else if (bodyRoll < 95) {
            this.constitution = new Constitution(Constitution.Type.PURE_YANG_BODY);
        } else {
            this.constitution = new Constitution(Constitution.Type.ICE_CONSTITUTION);
        }
    }

    public void addAgeHours(long hours) { this.ageHours += hours; }
    public double getAgeYears() { return ageHours / (24.0 * 30.0 * 12.0); }
    public int getMaxLongevityYears() { return realm.baseLongevityYears; }

    public boolean hasReachedLongevityLimit() {
        return getAgeYears() >= getMaxLongevityYears();
    }

    public double getCultivationEfficiency() {
        // Sem penalidade de envelhecimento
        double meridianPenalty = Math.max(0.2, 1.0 - (blockedMeridians * 0.08));
        return constitution.calculateTotalMultiplier(root) * meridianPenalty;
    }

    public void meditate(long hours, double ambientQiConcentration) {
        double gained = hours * ambientQiConcentration * getCultivationEfficiency();
        this.currentQi = Math.min(dantianCapacity, this.currentQi + gained);
    }

    public boolean attemptBreakthrough() {
        if (currentQi >= realm.requiredQi && realm != CultivationRealm.IMMORTAL_ASCENSION) {
            realm = realm.next();
            currentQi = 0;
            dantianCapacity = realm.requiredQi * 1.25;
            if (blockedMeridians > 0) blockedMeridians--;
            return true;
        }
        return false;
    }

    public CultivationRealm getRealm() { return realm; }
    public double getCurrentQi() { return currentQi; }
    public double getDantianCapacity() { return dantianCapacity; }
    public int getBlockedMeridians() { return blockedMeridians; }
    public SpiritualRoot getRoot() { return root; }
    public Constitution getConstitution() { return constitution; }
    public boolean isMeditating() { return isMeditating; }
    public void setMeditating(boolean meditating) { isMeditating = meditating; }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putLong("ageHours", ageHours);
        tag.putString("realm", realm.name());
        tag.putDouble("currentQi", currentQi);
        tag.putDouble("dantianCapacity", dantianCapacity);
        tag.putInt("blockedMeridians", blockedMeridians);
        tag.putString("rootAffinity", root.getAffinity().name());
        tag.putString("rootRarity", root.getRarity().name());
        tag.putDouble("rootMult", root.getBaseMultiplier());
        tag.putString("constitution", constitution.getType().name());
        tag.putBoolean("isMeditating", isMeditating);
        return tag;
    }

    public static BodyData load(CompoundTag tag) {
        BodyData body = new BodyData();
        body.ageHours = tag.getLong("ageHours");
        body.realm = CultivationRealm.valueOf(tag.getString("realm"));
        body.currentQi = tag.getDouble("currentQi");
        body.dantianCapacity = tag.getDouble("dantianCapacity");
        body.blockedMeridians = tag.getInt("blockedMeridians");
        body.root = new SpiritualRoot(
                SpiritualRoot.Affinity.valueOf(tag.getString("rootAffinity")),
                SpiritualRoot.Rarity.valueOf(tag.getString("rootRarity")),
                tag.getDouble("rootMult")
        );
        body.constitution = new Constitution(Constitution.Type.valueOf(tag.getString("constitution")));
        body.isMeditating = tag.getBoolean("isMeditating");
        return body;
    }
}
