package com.murim.worldofcultivation.alchemy;

public enum PillType {
    QI_GATHERING_PILL("Qi Gathering Pill", 250.0, 0),
    BODY_TEMPERING_PILL("Body Tempering Pill", 180.0, 0),
    MERIDIAN_CLEANSING_PILL("Meridian Cleansing Pill", 100.0, 1),
    PURE_YIN_PILL("Pure Yin Pill", 600.0, 0),
    ICE_SPIRIT_PILL("Ice Spirit Pill", 550.0, 0),
    FOUNDATION_PILL("Foundation Pill", 2500.0, 1);

    public final String displayName;
    public final double baseQiGain;
    public final int meridiansCleared;

    PillType(String displayName, double baseQiGain, int meridiansCleared) {
        this.displayName = displayName;
        this.baseQiGain = baseQiGain;
        this.meridiansCleared = meridiansCleared;
    }
}
