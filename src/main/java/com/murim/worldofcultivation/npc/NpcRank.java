package com.murim.worldofcultivation.npc;

public enum NpcRank {
    INDEPENDENT("Mestre Independente"),
    OUTER_DISCIPLE("Discipulo Externo"),
    INNER_DISCIPLE("Discipulo Interno"),
    CORE_DISCIPLE("Discipulo Principal"),
    ELDER("Anciao"),
    SECT_LEADER("Lider da Seita");

    public final String displayName;
    NpcRank(String displayName) { this.displayName = displayName; }
}
