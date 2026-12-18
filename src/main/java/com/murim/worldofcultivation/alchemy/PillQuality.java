package com.murim.worldofcultivation.alchemy;

public enum PillQuality {
    LOW("Baixa", 0.7),
    MEDIUM("Media", 1.0),
    HIGH("Alta", 1.4),
    PEAK("Apice", 1.9),
    SUPREME("Suprema", 2.6);

    public final String displayName;
    public final double potencyMultiplier;

    PillQuality(String displayName, double potencyMultiplier) {
        this.displayName = displayName;
        this.potencyMultiplier = potencyMultiplier;
    }
}
