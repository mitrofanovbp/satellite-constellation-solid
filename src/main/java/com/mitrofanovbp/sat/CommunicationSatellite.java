package com.mitrofanovbp.sat;

/**
 * Спутник связи.
 * Обновлено: доступ к состоянию/энергии только через state/energy.
 */
public final class CommunicationSatellite extends Satellite {
    private final int bandwidthMbps;

    public CommunicationSatellite(
            String id,
            String name,
            int bandwidthMbps,
            SatelliteState state,
            EnergySystem energy
    ) {
        super(id, name, state, energy);
        if (bandwidthMbps <= 0) {
            throw new IllegalArgumentException("bandwidthMbps must be > 0");
        }
        this.bandwidthMbps = bandwidthMbps;
    }

    public int getBandwidthMbps() {
        return bandwidthMbps;
    }

    @Override
    protected String missionName() {
        return "Relay communications";
    }

    @Override
    protected int missionEnergyCost() {
        // Чем больше пропускная способность, тем выше потребление (упрощенная модель)
        int base = 8;
        int variable = Math.min(20, bandwidthMbps / 50); // 0..20
        return base + variable;
    }

    @Override
    protected String performMission() {
        return "Relayed data at " + bandwidthMbps + " Mbps";
    }
}
