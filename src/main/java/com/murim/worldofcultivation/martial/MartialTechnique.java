package com.murim.worldofcultivation.martial;

public record MartialTechnique(
        String id,
        String name,
        MartialStyle style,
        double baseDamage,
        double postureDamage,
        double postureCost
) {
    public static final MartialTechnique PLUM_BLOSSOM_SLASH = new MartialTechnique(
            "plum_blossom_slash", "Plum Blossom Slash", MartialStyle.SWORD_ARTS, 8.0, 22.0, 12.0
    );
    public static final MartialTechnique IRON_FIST_BREAKER = new MartialTechnique(
            "iron_fist_breaker", "Iron Fist Breaker", MartialStyle.FIST_ARTS, 10.0, 35.0, 18.0
    );
    public static final MartialTechnique CLOUD_STEP = new MartialTechnique(
            "cloud_step", "Cloud Step", MartialStyle.MOVEMENT_TECHNIQUES, 0.0, 0.0, 10.0
    );
}
