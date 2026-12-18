package com.murim.worldofcultivation.core.calendar;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

public class WorldCalendar extends SavedData {
    private static final String DATA_NAME = "murim_world_calendar";

    // 1 hora Murim = 1000 ticks (50 segundos em tempo real, ajustavel)
    public static final long TICKS_PER_HOUR = 1000L;
    public static final long HOURS_PER_DAY = 24L;
    public static final long DAYS_PER_MONTH = 30L;
    public static final long MONTHS_PER_YEAR = 12L;

    private long totalHours = 0;

    public static WorldCalendar get(ServerLevel level) {
        return level.getServer().overworld().getDataStorage().computeIfAbsent(
                new Factory<>(WorldCalendar::new, WorldCalendar::load),
                DATA_NAME
        );
    }

    public void tick(long serverGameTime) {
        if (serverGameTime % TICKS_PER_HOUR == 0) {
            totalHours++;
            setDirty();
        }
    }

    public void advanceHours(long hours) {
        this.totalHours += hours;
        setDirty();
    }

    public long getTotalHours() { return totalHours; }
    public long getYear() { return (totalHours / (HOURS_PER_DAY * DAYS_PER_MONTH * MONTHS_PER_YEAR)) + 1; }
    public long getMonth() { return ((totalHours / (HOURS_PER_DAY * DAYS_PER_MONTH)) % MONTHS_PER_YEAR) + 1; }
    public long getDay() { return ((totalHours / HOURS_PER_DAY) % DAYS_PER_MONTH) + 1; }
    public long getHour() { return totalHours % HOURS_PER_DAY; }

    public String getFormattedDate() {
        return String.format("Ano %d, Mes %d, Dia %d - %02d:00", getYear(), getMonth(), getDay(), getHour());
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        tag.putLong("totalHours", totalHours);
        return tag;
    }

    public static WorldCalendar load(CompoundTag tag, HolderLookup.Provider registries) {
        WorldCalendar calendar = new WorldCalendar();
        calendar.totalHours = tag.getLong("totalHours");
        return calendar;
    }
}
