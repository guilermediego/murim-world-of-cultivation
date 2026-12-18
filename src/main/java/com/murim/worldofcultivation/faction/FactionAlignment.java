package com.murim.worldofcultivation.faction;

public enum FactionAlignment {
    ORTHODOX("Ortodoxa"),
    DEMONIC("Demoniaca"),
    NEUTRAL("Neutra"),
    ALLIANCE("Alianca");

    public final String displayName;

    FactionAlignment(String displayName) {
        this.displayName = displayName;
    }
}
