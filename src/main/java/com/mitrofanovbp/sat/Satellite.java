package com.mitrofanovbp.sat;

/**
 * Абстрактный спутник.
 * - Нет прямых полей isActive/batteryLevel (инкапсуляция)
 * - Используется композиция state и energy
 * - Наследники расширяются без модификации базового класса (OCP)
 */
public abstract class Satellite {
    private final String id;
    private final String name;

    protected final SatelliteState state;
    protected final EnergySystem energy;

    protected Satellite(String id, String name, SatelliteState state, EnergySystem energy) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id is required");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name is required");
        if (state == null) throw new IllegalArgumentException("state is required");
        if (energy == null) throw new IllegalArgumentException("energy is required");
        this.id = id;
        this.name = name;
        this.state = state;
        this.energy = energy;
    }

    public final String getId() {
        return id;
    }

    public final String getName() {
        return name;
    }

    public final boolean isActive() {
        return state.isActive();
    }

    public final int getBatteryLevel() {
        return energy.getBatteryLevel();
    }

    public void activate() {
        state.activate();
    }

    public void deactivate() {
        state.deactivate();
    }

    /**
     * Шаблонный метод: проверяет состояние и энергию, затем делегирует миссию наследнику.
     * Это сохраняет полиморфизм и обеспечивает одинаковые пред- и постусловия (LSP).
     */
    public final MissionResult runMission() {
        final String missionName = missionName();

        if (!state.isActive()) {
            return new MissionResult(
                    id,
                    getClass().getSimpleName(),
                    missionName,
                    false,
                    "Satellite is inactive",
                    energy.getBatteryLevel()
            );
        }

        int required = missionEnergyCost();
        if (!energy.hasEnough(required)) {
            return new MissionResult(
                    id,
                    getClass().getSimpleName(),
                    missionName,
                    false,
                    "Not enough battery (required=" + required + ", available=" + energy.getBatteryLevel() + ")",
                    energy.getBatteryLevel()
            );
        }

        try {
            energy.consume(required);
            String message = performMission();
            return new MissionResult(
                    id,
                    getClass().getSimpleName(),
                    missionName,
                    true,
                    message,
                    energy.getBatteryLevel()
            );
        } catch (RuntimeException ex) {
            return new MissionResult(
                    id,
                    getClass().getSimpleName(),
                    missionName,
                    false,
                    "Mission failed: " + ex.getMessage(),
                    energy.getBatteryLevel()
            );
        }
    }

    /**
     * Название миссии для отчетов/логов.
     */
    protected abstract String missionName();

    /**
     * Энергозатраты миссии.
     */
    protected abstract int missionEnergyCost();

    /**
     * Непосредственная логика миссии для конкретного спутника.
     */
    protected abstract String performMission();

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", active=" + state.isActive() +
                ", battery=" + energy.getBatteryLevel() + "/" + energy.getCapacity() +
                '}';
    }
}
