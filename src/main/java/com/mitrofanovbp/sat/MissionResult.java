package com.mitrofanovbp.sat;

public record MissionResult(
        String satelliteId,
        String satelliteType,
        String missionName,
        boolean success,
        String message,
        int batteryAfter
) {
}
