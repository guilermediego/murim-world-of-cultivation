package com.murim.worldofcultivation.npc;

public enum NpcGoal {
    CULTIVATING("Meditando em Cultivo"),
    TRAINING("Treinando Artes Marciais"),
    PATROLLING("Patrulhando Territorio"),
    TRAVELING("Viajando pelo Murim"),
    SKIRMISHING("Em Conflito de Seita");

    public final String displayName;
    NpcGoal(String displayName) { this.displayName = displayName; }
}
