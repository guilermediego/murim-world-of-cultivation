package com.murim.worldofcultivation.herb;

import com.murim.worldofcultivation.cultivation.SpiritualRoot;

public enum HerbSpecies {
    SPIRIT_GRASS("Spirit Grass", SpiritualRoot.Affinity.WOOD, 1.0, 10),
    BLOOD_LOTUS("Blood Lotus", SpiritualRoot.Affinity.FIRE, 1.5, 50),
    ICE_SNOW_LOTUS("Ice Snow Lotus", SpiritualRoot.Affinity.ICE, 2.2, 100),
    YIN_YANG_GINSENG("Yin-Yang Ginseng", SpiritualRoot.Affinity.YIN, 2.5, 500),
    MILLENNIAL_GINSENG("Millennial Spirit Ginseng", SpiritualRoot.Affinity.EARTH, 4.0, 1000);

    public final String displayName;
    public final SpiritualRoot.Affinity affinity;
    public final double basePotency;
    public final int idealMaturityYears;

    HerbSpecies(String displayName, SpiritualRoot.Affinity affinity, double basePotency, int idealMaturityYears) {
        this.displayName = displayName;
        this.affinity = affinity;
        this.basePotency = basePotency;
        this.idealMaturityYears = idealMaturityYears;
    }
}
