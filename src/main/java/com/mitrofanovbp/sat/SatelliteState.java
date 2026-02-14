package com.mitrofanovbp.sat;

/**
 * Отвечает только за состояние спутника (активен/не активен).
 * SRP: управление состоянием вынесено из Satellite.
 */
public final class SatelliteState {
    private boolean active;

    public SatelliteState(boolean initialActive) {
        this.active = initialActive;
    }

    public boolean isActive() {
        return active;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
    }

    @Override
    public String toString() {
        return "SatelliteState{" +
                "active=" + active +
                '}';
    }
}
