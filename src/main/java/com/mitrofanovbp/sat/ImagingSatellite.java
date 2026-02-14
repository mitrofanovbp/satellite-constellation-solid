package com.mitrofanovbp.sat;

/**
 * Спутник наблюдения (съемка).
 * Обновлено: доступ к состоянию/энергии только через state/energy.
 */
public final class ImagingSatellite extends Satellite {
    private final int resolutionMetersPerPixel;

    public ImagingSatellite(
            String id,
            String name,
            int resolutionMetersPerPixel,
            SatelliteState state,
            EnergySystem energy
    ) {
        super(id, name, state, energy);
        if (resolutionMetersPerPixel <= 0) {
            throw new IllegalArgumentException("resolutionMetersPerPixel must be > 0");
        }
        this.resolutionMetersPerPixel = resolutionMetersPerPixel;
    }

    public int getResolutionMetersPerPixel() {
        return resolutionMetersPerPixel;
    }

    @Override
    protected String missionName() {
        return "Capture imagery";
    }

    @Override
    protected int missionEnergyCost() {
        // Чем выше качество (меньше м/пикс), тем больше потребление.
        // 1 m/px -> ~30, 10 m/px -> ~12 (грубо)
        int cost = 10 + Math.max(0, (12 - resolutionMetersPerPixel));
        return Math.min(35, Math.max(12, cost));
    }

    @Override
    protected String performMission() {
        return "Captured imagery at " + resolutionMetersPerPixel + " m/px";
    }
}
