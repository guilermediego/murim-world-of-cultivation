package com.murim.worldofcultivation.martial;

public enum MasteryTier {
    APPRENTICE("Apprentice", 0, 1.00, 1.00),
    FAMILIAR("Familiar", 100, 1.15, 0.90),
    EXPERT("Expert", 300, 1.35, 0.80),
    MASTER("Master", 700, 1.65, 0.65);

    public final String displayName;
    public final int requiredPoints;
    public final double powerMultiplier;
    public final double postureCostMultiplier;

    MasteryTier(String displayName, int requiredPoints, double powerMultiplier, double postureCostMultiplier) {
        this.displayName = displayName;
        this.requiredPoints = requiredPoints;
        this.powerMultiplier = powerMultiplier;
        this.postureCostMultiplier = postureCostMultiplier;
    }

    public static MasteryTier fromPoints(int points) {
        MasteryTier result = APPRENTICE;
        for (MasteryTier tier : values()) {
            if (points >= tier.requiredPoints) result = tier;
        }
        return result;
    }
}
