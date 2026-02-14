package com.mitrofanovbp.sat;

import java.util.List;

public final class Main {
    public static void main(String[] args) {
        SatelliteConstellation constellation = new SatelliteConstellation();

        Satellite comm = new CommunicationSatellite(
                "SAT-COMM-1",
                "Comms Alpha",
                250,
                new SatelliteState(true),
                new EnergySystem(100, 60)
        );

        Satellite img = new ImagingSatellite(
                "SAT-IMG-1",
                "Imager Beta",
                3,
                new SatelliteState(true),
                new EnergySystem(100, 45)
        );

        Satellite img2 = new ImagingSatellite(
                "SAT-IMG-2",
                "Imager Gamma",
                8,
                new SatelliteState(false),
                new EnergySystem(100, 80)
        );

        constellation.addSatellite(comm);
        constellation.addSatellite(img);
        constellation.addSatellite(img2);

        System.out.println("Initial:");
        for (Satellite s : constellation.getSatellites()) {
            System.out.println("  " + s);
        }

        System.out.println("\nRun missions:");
        List<MissionResult> results = constellation.runAllMissions();
        for (MissionResult r : results) {
            System.out.printf(
                    "  [%s] %s | success=%s | %s | batteryAfter=%d%n",
                    r.satelliteId(), r.missionName(), r.success(), r.message(), r.batteryAfter()
            );
        }

        System.out.println("\nActivate all and retry:");
        constellation.activateAll();
        results = constellation.runAllMissions();
        for (MissionResult r : results) {
            System.out.printf(
                    "  [%s] %s | success=%s | %s | batteryAfter=%d%n",
                    r.satelliteId(), r.missionName(), r.success(), r.message(), r.batteryAfter()
            );
        }

        System.out.println("\nFinal:");
        for (Satellite s : constellation.getSatellites()) {
            System.out.println("  " + s);
        }
    }
}
