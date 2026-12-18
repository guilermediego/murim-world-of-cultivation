package com.murim.worldofcultivation.alchemy;

import com.murim.worldofcultivation.herb.HerbSpecies;

import java.util.List;

public record AlchemyRecipe(PillType result, HerbSpecies mainHerb, double minHerbAgeYears, int difficulty) {
    public static final List<AlchemyRecipe> RECIPES = List.of(
            new AlchemyRecipe(PillType.QI_GATHERING_PILL, HerbSpecies.SPIRIT_GRASS, 1.0, 1),
            new AlchemyRecipe(PillType.BODY_TEMPERING_PILL, HerbSpecies.BLOOD_LOTUS, 5.0, 2),
            new AlchemyRecipe(PillType.MERIDIAN_CLEANSING_PILL, HerbSpecies.YIN_YANG_GINSENG, 10.0, 4),
            new AlchemyRecipe(PillType.ICE_SPIRIT_PILL, HerbSpecies.ICE_SNOW_LOTUS, 20.0, 5),
            new AlchemyRecipe(PillType.FOUNDATION_PILL, HerbSpecies.MILLENNIAL_GINSENG, 100.0, 8)
    );
}
