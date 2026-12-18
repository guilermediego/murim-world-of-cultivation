package com.murim.worldofcultivation.combat;

import com.murim.worldofcultivation.core.persistence.MurimAttachments;
import com.murim.worldofcultivation.martial.MartialTechnique;
import com.murim.worldofcultivation.martial.MasteryTier;
import com.murim.worldofcultivation.reincarnation.SoulData;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class CombatManager {
    private static final Map<UUID, CombatState> STATES = new ConcurrentHashMap<>();

    public static CombatState getState(ServerPlayer player) {
        return STATES.computeIfAbsent(player.getUUID(), id -> new CombatState());
    }

    public static void tickAll() {
        STATES.values().forEach(CombatState::tick);
    }

    public static void performAttack(ServerPlayer attacker, ServerPlayer defender, MartialTechnique technique, boolean heavy) {
        CombatState atkState = getState(attacker);
        CombatState defState = getState(defender);

        if (atkState.isPostureBroken()) {
            attacker.sendSystemMessage(Component.literal("§cSua postura esta quebrada! Voce nao pode atacar."));
            return;
        }

        // Maestria vem da ALMA (preservada apos reencarnacao)
        SoulData soul = attacker.getData(MurimAttachments.SOUL_DATA);
        int points = soul.getTechniqueMastery(technique.id());
        MasteryTier tier = MasteryTier.fromPoints(points);

        double postureCost = technique.postureCost() * tier.postureCostMultiplier * (heavy ? 1.5 : 1.0);
        atkState.consumePosture(postureCost);

        int combo = heavy ? 0 : atkState.nextComboStep();
        double baseDmg = technique.baseDamage() * tier.powerMultiplier * (heavy ? 1.6 : 1.0 + (combo * 0.1));
        double postureDmg = technique.postureDamage() * (heavy ? 1.8 : 1.0);

        // 1. Checa Parry Perfeito
        if (defState.isParrying()) {
            atkState.consumePosture(postureDmg * 1.5);
            attacker.sendSystemMessage(Component.literal("§6[Parry!]§r Seu ataque foi desviado!"));
            defender.sendSystemMessage(Component.literal("§a[Parry Perfeito!]§r Postura do oponente abalada."));
            return;
        }

        // 2. Checa Bloqueio Comum
        if (defState.isBlocking()) {
            defState.consumePosture(postureDmg);
            baseDmg *= 0.25;
            if (defState.isPostureBroken()) {
                defender.sendSystemMessage(Component.literal("§4[Quebra de Postura!]§r Sua guarda ruiu!"));
                attacker.sendSystemMessage(Component.literal("§6[Quebra de Postura!]§r Oponente vulneravel!"));
            }
        } else if (defState.isPostureBroken()) {
            baseDmg *= 1.8; // Dano critico em guarda quebrada
        }

        defender.hurt(attacker.damageSources().playerAttack(attacker), (float) baseDmg);

        // Evolui maestria na Alma
        soul.setTechniqueMastery(technique.id(), points + (heavy ? 4 : 2));
    }
}
