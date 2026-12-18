package com.murim.worldofcultivation.cultivation;

public class Constitution {
    public enum Type {
        MORTAL_BODY("Corpo Mortal", 1.0),
        PURE_YIN_BODY("Pure Yin Body", 10.0),
        PURE_YANG_BODY("Pure Yang Body", 10.0),
        HEAVENLY_BODY("Heavenly Body", 15.0),
        DRAGON_BLOOD_BODY("Dragon Blood Body", 12.0),
        ICE_CONSTITUTION("Ice Constitution", 6.0);

        public final String displayName;
        public final double baseMultiplier;

        Type(String displayName, double baseMultiplier) {
            this.displayName = displayName;
            this.baseMultiplier = baseMultiplier;
        }
    }

    private final Type type;

    public Constitution(Type type) {
        this.type = type;
    }

    public Type getType() { return type; }

    public double calculateTotalMultiplier(SpiritualRoot root) {
        double synergy = 1.0;

        // Exemplo de referencia: Pure Yin Body (10x) + Ice (2x) + Sinergia (2x) = 40x
        if (type == Type.PURE_YIN_BODY && (root.getAffinity() == SpiritualRoot.Affinity.ICE || root.getAffinity() == SpiritualRoot.Affinity.YIN)) {
            synergy = 2.0;
        } else if (type == Type.PURE_YANG_BODY && (root.getAffinity() == SpiritualRoot.Affinity.FIRE || root.getAffinity() == SpiritualRoot.Affinity.YANG)) {
            synergy = 2.0;
        } else if (type == Type.ICE_CONSTITUTION && root.getAffinity() == SpiritualRoot.Affinity.ICE) {
            synergy = 2.5;
        }

        return type.baseMultiplier * root.getBaseMultiplier() * synergy;
    }
}
