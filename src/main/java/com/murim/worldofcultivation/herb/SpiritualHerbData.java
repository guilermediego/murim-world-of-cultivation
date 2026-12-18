package com.murim.worldofcultivation.herb;

import com.murim.worldofcultivation.core.calendar.WorldCalendar;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;

import java.util.UUID;

public class SpiritualHerbData {
    private final UUID id;
    private final HerbSpecies species;
    private final BlockPos position;
    private final long plantedAtHour;
    private final double soilQiConcentration;

    public SpiritualHerbData(UUID id, HerbSpecies species, BlockPos position, long plantedAtHour, double soilQiConcentration) {
        this.id = id;
        this.species = species;
        this.position = position;
        this.plantedAtHour = plantedAtHour;
        this.soilQiConcentration = soilQiConcentration;
    }

    public long getAgeHours(long currentWorldHour) {
        return Math.max(0, currentWorldHour - plantedAtHour);
    }

    public double getAgeYears(long currentWorldHour) {
        long hours = getAgeHours(currentWorldHour);
        return hours / (double) (WorldCalendar.HOURS_PER_DAY * WorldCalendar.DAYS_PER_MONTH * WorldCalendar.MONTHS_PER_YEAR);
    }

    public double getQualityScore(long currentWorldHour) {
        double ageYears = getAgeYears(currentWorldHour);
        double ageFactor = 1.0 + Math.log10(1.0 + ageYears);
        return species.basePotency * ageFactor * Math.max(0.5, soilQiConcentration);
    }

    public UUID getId() { return id; }
    public HerbSpecies getSpecies() { return species; }
    public BlockPos getPosition() { return position; }
    public long getPlantedAtHour() { return plantedAtHour; }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putUUID("id", id);
        tag.putString("species", species.name());
        tag.putInt("x", position.getX());
        tag.putInt("y", position.getY());
        tag.putInt("z", position.getZ());
        tag.putLong("plantedAtHour", plantedAtHour);
        tag.putDouble("soilQi", soilQiConcentration);
        return tag;
    }

    public static SpiritualHerbData load(CompoundTag tag) {
        return new SpiritualHerbData(
                tag.getUUID("id"),
                HerbSpecies.valueOf(tag.getString("species")),
                new BlockPos(tag.getInt("x"), tag.getInt("y"), tag.getInt("z")),
                tag.getLong("plantedAtHour"),
                tag.getDouble("soilQi")
        );
    }
}
