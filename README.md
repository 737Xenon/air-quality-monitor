# Urban Air Quality and Green Space Monitor

CSC61204 Software Construction group assignment, Scenario 5 (SDG 11.6 and 11.7).

## Requirements
- JDK 17 or newer
- Maven 3.9 or newer

## Build, test and run
```
mvn verify
java -jar target/air-quality-monitor-1.0.0.jar
java -jar target/air-quality-monitor-1.0.0.jar sample
```
The first run command uses the live Open-Meteo Air Quality API. The `sample` argument uses offline demo data (AQI 165) so alerts can be shown on demand.

Coverage report: `target/site/jacoco/index.html`

## Structure
- model: AqiCategory, AirQualityReading, District, Park, ActivityAdvice, UserGroup, CitizenReport
- strategy: AdviceStrategy with General, Children, Elderly and Asthmatic implementations
- observer: PollutionAlertObserver with Citizen, School, ParkManager and DistrictOffice implementations
- api: AirQualityApiClient, OpenMeteoAirQualityClient, SampleAirQualityClient, ApiException
- service: AirQualityMonitor (subject), AdviceService, ParkRecommendationService, CitizenReportService
- repository: DistrictRepository (districts.json)
- controller and view: AirQualityController and AirQualityView (Swing MVC)
