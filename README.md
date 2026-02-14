# Satellite Constellation — SOLID-рефакторинг

Полноценный пример управления группировкой спутников, переработанный по принципам SOLID: состояние и энергия вынесены в
отдельные классы, базовый абстрактный спутник расширяется без правок, миссии выполняются полиморфно.

## Стек и требования

- Java 17+
- Maven 3.8+ (для сборки jar)

## Структура

- `src/main/java/com/mitrofanovbp/sat/`
    - `Main` — демонстрационный сценарий.
    - `Satellite` — базовый абстрактный класс, использует композицию `SatelliteState` и `EnergySystem`.
    - `SatelliteState` — отвечает только за активность (SRP).
    - `EnergySystem` — отвечает только за заряд батареи (SRP).
    - `CommunicationSatellite`, `ImagingSatellite` — конкретные спутники, добавляют свою миссию и энергозатраты (OCP).
    - `SatelliteConstellation` — менеджер созвездия: хранит список, активирует, перезаряжает, запускает миссии.
    - `MissionResult` — неизменяемый DTO для результатов миссий.

## Как собрать и запустить

### Maven

```bash
mvn -q clean package
java -jar target/satellite-constellation-solid-1.0.0.jar
```

### Ожидаемый вывод демо

```
Initial:
  CommunicationSatellite{id='SAT-COMM-1', name='Comms Alpha', active=true, battery=60/100}
  ImagingSatellite{id='SAT-IMG-1', name='Imager Beta', active=true, battery=45/100}
  ImagingSatellite{id='SAT-IMG-2', name='Imager Gamma', active=false, battery=80/100}

Run missions:
  [SAT-COMM-1] Relay communications | success=true | Relayed data at 250 Mbps | batteryAfter=47
  [SAT-IMG-1] Capture imagery | success=true | Captured imagery at 3 m/px | batteryAfter=26
  [SAT-IMG-2] Capture imagery | success=false | Satellite is inactive | batteryAfter=80

Activate all and retry:
  [SAT-COMM-1] Relay communications | success=true | Relayed data at 250 Mbps | batteryAfter=34
  [SAT-IMG-1] Capture imagery | success=true | Captured imagery at 3 m/px | batteryAfter=7
  [SAT-IMG-2] Capture imagery | success=true | Captured imagery at 8 m/px | batteryAfter=66

Final:
  CommunicationSatellite{id='SAT-COMM-1', name='Comms Alpha', active=true, battery=34/100}
  ImagingSatellite{id='SAT-IMG-1', name='Imager Beta', active=true, battery=7/100}
  ImagingSatellite{id='SAT-IMG-2', name='Imager Gamma', active=true, battery=66/100}
```

## SOLID, что сделано

- **SRP**: `SatelliteState` и `EnergySystem` отвечают каждый за свою зону; `Satellite` только координирует.
- **OCP**: новые типы спутников добавляются через наследование `Satellite` без правок базового класса.
- **LSP**: общие предусловия/постусловия для миссий в `Satellite.runMission()`, наследники подставимы.
- Готова база для **ISP** и **DIP** (можно вводить интерфейсы миссий/энергосистем позже).
