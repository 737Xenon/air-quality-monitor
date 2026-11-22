# Urban Air Quality and Green Space Monitor

CSC61204 Software Construction group assignment, Scenario 5 (SDG 11.6 and 11.7).

## Requirements
- JDK 17 or newer
- Maven 3.9 or newer

## Build, test and run
```
mvn verify
java -jar target/air-quality-monitor-1.0.0.jar
```
Coverage report: `target/site/jacoco/index.html`

## Structure
model, strategy (advice rules per group), observer (threshold alerts), api (provider interface), service, util.
Still to add: AirQualityApiClient (Open-Meteo), controllers, Swing views, report repository.
