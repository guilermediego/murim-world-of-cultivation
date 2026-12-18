package com.murim.worldofcultivation.cultivation;

public class SpiritualRoot {
    public enum Rarity { COMMON, UNCOMMON, RARE, EPIC, LEGENDARY, MYTHICAL, DIVINE, PRIMORDIAL }
    public enum Affinity { FIRE, WATER, ICE, EARTH, WOOD, METAL, WIND, LIGHTNING, LIGHT, DARKNESS, YIN, YANG }

    private final Affinity affinity;
    private final Rarity rarity;
    private final double baseMultiplier;

    public SpiritualRoot(Affinity affinity, Rarity rarity, double baseMultiplier) {
        this.affinity = affinity;
        this.rarity = rarity;
        this.baseMultiplier = baseMultiplier;
    }

    public Affinity getAffinity() { return affinity; }
    public Rarity getRarity() { return rarity; }
    public double getBaseMultiplier() { return baseMultiplier; }
}
