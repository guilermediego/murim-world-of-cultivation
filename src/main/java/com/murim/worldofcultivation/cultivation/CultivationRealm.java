package com.murim.worldofcultivation.cultivation;

public enum CultivationRealm {
    MORTAL("Mortal Realm", 100, 80),
    BODY_TEMPERING("Body Tempering", 500, 120),
    QI_GATHERING("Qi Gathering", 1500, 180),
    QI_CONDENSATION("Qi Condensation", 5000, 260),
    FOUNDATION_ESTABLISHMENT("Foundation Establishment", 15000, 400),
    CORE_FORMATION("Core Formation", 50000, 700),
    NASCENT_SOUL("Nascent Soul", 150000, 1200),
    SOUL_TRANSFORMATION("Soul Transformation", 500000, 2500),
    VOID_REFINEMENT("Void Refinement", 1500000, 5000),
    IMMORTAL_ASCENSION("Immortal Ascension", 5000000, 15000);

    public final String displayName;
    public final double requiredQi;
    public final int baseLongevityYears;

    CultivationRealm(String displayName, double requiredQi, int baseLongevityYears) {
        this.displayName = displayName;
        this.requiredQi = requiredQi;
        this.baseLongevityYears = baseLongevityYears;
    }

    public CultivationRealm next() {
        int nextOrdinal = this.ordinal() + 1;
        return nextOrdinal < values().length ? values()[nextOrdinal] : this;
    }
}
