package com.murim.worldofcultivation.martial;

public enum MartialStyle {
    SWORD_ARTS("Sword Arts"),
    SPEAR_ARTS("Spear Arts"),
    FIST_ARTS("Fist Arts"),
    PALM_TECHNIQUES("Palm Techniques"),
    MOVEMENT_TECHNIQUES("Movement Techniques"),
    INTERNAL_CULTIVATION("Internal Cultivation");

    public final String displayName;
    MartialStyle(String displayName) { this.displayName = displayName; }
}
