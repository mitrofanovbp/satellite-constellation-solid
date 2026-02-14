package com.mitrofanovbp.sat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Управление спутниковой группировкой.
 * Взаимодействие со спутниками идёт через их публичные методы,
 * все операции энергии/состояния делегированы в соответствующие классы.
 */
public final class SatelliteConstellation {
    private final List<Satellite> satellites = new ArrayList<>();

    public void addSatellite(Satellite satellite) {
        satellites.add(Objects.requireNonNull(satellite, "satellite"));
    }

    public List<Satellite> getSatellites() {
        return Collections.unmodifiableList(satellites);
    }

    public Satellite findById(String id) {
        for (Satellite s : satellites) {
            if (s.getId().equals(id)) return s;
        }
        return null;
    }

    public List<MissionResult> runAllMissions() {
        List<MissionResult> results = new ArrayList<>();
        for (Satellite s : satellites) {
            results.add(s.runMission());
        }
        return results;
    }

    public void activateAll() {
        for (Satellite s : satellites) {
            s.activate();
        }
    }

    public void deactivateAll() {
        for (Satellite s : satellites) {
            s.deactivate();
        }
    }

    public void rechargeAllToFull() {
        for (Satellite s : satellites) {
            // взаимодействие с энергией через EnergySystem
            s.energy.rechargeToFull();
        }
    }

    public void rechargeById(String id, int amount) {
        Satellite s = findById(id);
        if (s == null) {
            throw new IllegalArgumentException("Satellite not found: " + id);
        }
        s.energy.recharge(amount);
    }
}
