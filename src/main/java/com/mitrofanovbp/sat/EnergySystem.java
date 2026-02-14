package com.mitrofanovbp.sat;

/**
 * Отвечает только за управление зарядом батареи спутника.
 * SRP: управление энергией вынесено из Satellite.
 */
public final class EnergySystem {
    private final int capacity;
    private int batteryLevel;

    public EnergySystem(int capacity, int initialLevel) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be > 0");
        }
        if (initialLevel < 0 || initialLevel > capacity) {
            throw new IllegalArgumentException("initialLevel must be in [0, capacity]");
        }
        this.capacity = capacity;
        this.batteryLevel = initialLevel;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    public boolean hasEnough(int amount) {
        if (amount < 0) throw new IllegalArgumentException("amount must be >= 0");
        return batteryLevel >= amount;
    }

    /**
     * Потребляет заряд. Если заряда недостаточно — бросает исключение.
     */
    public void consume(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("amount must be >= 0");
        }
        if (amount > batteryLevel) {
            throw new IllegalStateException(
                    "Not enough battery: required=" + amount + ", available=" + batteryLevel
            );
        }
        batteryLevel -= amount;
    }

    /**
     * Подзарядка. Значение ограничивается capacity.
     */
    public void recharge(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("amount must be >= 0");
        }
        batteryLevel = Math.min(capacity, batteryLevel + amount);
    }

    /**
     * Полная зарядка.
     */
    public void rechargeToFull() {
        batteryLevel = capacity;
    }

    @Override
    public String toString() {
        return "EnergySystem{" +
                "capacity=" + capacity +
                ", batteryLevel=" + batteryLevel +
                '}';
    }
}
