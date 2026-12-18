package com.murim.worldofcultivation.reincarnation;

import com.murim.worldofcultivation.core.persistence.MurimAttachments;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class ReincarnationManager {

    public static void checkLongevityAndReincarnate(ServerPlayer player) {
        BodyData body = player.getData(MurimAttachments.BODY_DATA);
        if (body.hasReachedLongevityLimit()) {
            triggerReincarnation(player);
        }
    }

    public static void triggerReincarnation(ServerPlayer player) {
        SoulData soul = player.getData(MurimAttachments.SOUL_DATA);
        soul.addPastLife();

        BodyData newBody = new BodyData();
        player.setData(MurimAttachments.BODY_DATA, newBody);

        player.sendSystemMessage(Component.literal(
                "§6[Reencarnacao]§r Sua longevidade chegou ao fim. Sua alma preservou sua maestria e despertou no corpo n. "
                        + (soul.getPastLives() + 1)
                        + " (" + newBody.getConstitution().getType().displayName
                        + " | Raiz: " + newBody.getRoot().getAffinity() + " - " + newBody.getRoot().getRarity() + ")."
        ));
    }
}
