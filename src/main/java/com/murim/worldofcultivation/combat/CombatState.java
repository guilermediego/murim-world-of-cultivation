package com.murim.worldofcultivation.combat;

public class CombatState {
    private double maxPosture = 100.0;
    private double currentPosture = 100.0;

    private boolean blocking = false;
    private int parryWindowTicks = 0;      // Janela precisa (ex: 6 ticks = 0.3s)
    private int postureBrokenTicks = 0;    // Vulneravel apos quebra de postura
    private int comboStep = 0;
    private int comboResetTicks = 0;

    public void tick() {
        if (parryWindowTicks > 0) parryWindowTicks--;
        if (postureBrokenTicks > 0) {
            postureBrokenTicks--;
            if (postureBrokenTicks == 0) {
                currentPosture = maxPosture * 0.6;
            }
        } else if (!blocking && currentPosture < maxPosture) {
            // Recuperacao natural de postura
            currentPosture = Math.min(maxPosture, currentPosture + 0.6);
        }

        if (comboResetTicks > 0) {
            comboResetTicks--;
            if (comboResetTicks == 0) comboStep = 0;
        }
    }

    public void startBlock() {
        this.blocking = true;
        this.parryWindowTicks = 6; // 0.3s para parry perfeito
    }

    public void stopBlock() {
        this.blocking = false;
        this.parryWindowTicks = 0;
    }

    public boolean isParrying() { return parryWindowTicks > 0; }
    public boolean isBlocking() { return blocking; }
    public boolean isPostureBroken() { return postureBrokenTicks > 0; }

    public void consumePosture(double amount) {
        currentPosture = Math.max(0, currentPosture - amount);
        if (currentPosture <= 0) {
            postureBrokenTicks = 60; // 3 segundos vulneravel
            blocking = false;
        }
    }

    public int nextComboStep() {
        comboStep = (comboStep % 3) + 1; // Combo de 3 golpes
        comboResetTicks = 40;
        return comboStep;
    }

    public double getCurrentPosture() { return currentPosture; }
    public double getMaxPosture() { return maxPosture; }
    public int getComboStep() { return comboStep; }
}
