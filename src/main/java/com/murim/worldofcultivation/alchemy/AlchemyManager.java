package com.murim.worldofcultivation.alchemy;

import com.murim.worldofcultivation.core.calendar.WorldCalendar;
import com.murim.worldofcultivation.herb.SpiritualHerbData;
import net.minecraft.server.level.ServerLevel;

public class AlchemyManager {

    public static PillQuality refinePill(ServerLevel level, AlchemyRecipe recipe, SpiritualHerbData herb, int alchemistLevel) {
        long currentHour = WorldCalendar.get(level).getTotalHours();
        double realAge = herb.getAgeYears(currentHour);

        if (herb.getSpecies() != recipe.mainHerb() || realAge < recipe.minHerbAgeYears()) {
            return null;
        }

        double score = herb.getQualityScore(currentHour) + (alchemistLevel * 0.5) - (recipe.difficulty() * 0.3);

        if (score >= 7.5) return PillQuality.SUPREME;
        if (score >= 5.5) return PillQuality.PEAK;
        if (score >= 3.8) return PillQuality.HIGH;
        if (score >= 2.2) return PillQuality.MEDIUM;
        return PillQuality.LOW;
    }

    public static double calculateEffectiveQi(PillType pill, PillQuality quality) {
        return pill.baseQiGain * quality.potencyMultiplier;
    }
}
