package taylors.airquality.api;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import taylors.airquality.api.dto.AirQualityResponse;
import taylors.airquality.model.AirQualityReading;
import taylors.airquality.model.District;
import taylors.airquality.util.Constants;
import taylors.airquality.util.Messages;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Locale;

/** Live client for the Open-Meteo Air Quality API. */
public class OpenMeteoAirQualityClient implements AirQualityApiClient {
    private static final String SOURCE_NAME = "Open-Meteo";
    private static final String QUERY = "?latitude=%s&longitude=%s&current=pm10,pm2_5,us_aqi";

    private final String baseUrl;
    private final Duration timeout;
    private final HttpClient httpClient;
    private final Gson gson = new Gson();

    /** Creates a client for the public Open-Meteo endpoint. */
    public OpenMeteoAirQualityClient() {
        this(Constants.AIR_QUALITY_ENDPOINT, Duration.ofSeconds(Constants.API_TIMEOUT_SECONDS));
    }

    /** Creates a client for any endpoint and timeout, which lets tests use a local server. */
    public OpenMeteoAirQualityClient(String baseUrl, Duration timeout) {
        this.baseUrl = baseUrl;
        this.timeout = timeout;
        this.httpClient = HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1).connectTimeout(timeout).build();
    }

    @Override
    public String getSourceName() {
        return SOURCE_NAME;
    }

    @Override
    public AirQualityReading fetchReading(District district) throws ApiException {
        try {
            HttpResponse<String> response = httpClient.send(buildRequest(district),
                    HttpResponse.BodyHandlers.ofString());
            return handle(district, response);
        } catch (IOException e) {
            throw new ApiException(Messages.API_UNREACHABLE, Constants.NO_HTTP_STATUS, e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ApiException(Messages.API_INTERRUPTED, Constants.NO_HTTP_STATUS, e);
        }
    }

    private HttpRequest buildRequest(District district) {
        String query = String.format(Locale.ROOT, QUERY, district.getLatitude(), district.getLongitude());
        return HttpRequest.newBuilder(URI.create(baseUrl + query)).timeout(timeout).GET().build();
    }

    private AirQualityReading handle(District district, HttpResponse<String> response) throws ApiException {
        int code = response.statusCode();
        if (code >= Constants.HTTP_OK_MIN && code <= Constants.HTTP_OK_MAX) {
            return parseJson(response.body(), district);
        }
        if (code == Constants.HTTP_NOT_FOUND) {
            throw new ApiException(Messages.API_NOT_FOUND, code);
        }
        if (code >= Constants.HTTP_SERVER_ERROR_MIN) {
            throw new ApiException(Messages.API_SERVER_PROBLEM, code);
        }
        throw new ApiException(Messages.API_UNEXPECTED + " (code " + code + ").", code);
    }

    AirQualityReading parseJson(String body, District district) throws ApiException {
        try {
            AirQualityResponse response = gson.fromJson(body, AirQualityResponse.class);
            if (response == null || response.current() == null || response.current().usAqi() == null) {
                throw new ApiException(Messages.API_INCOMPLETE, Constants.HTTP_OK_MIN);
            }
            AirQualityResponse.Current current = response.current();
            return new AirQualityReading(district, orMissing(current.pm25()), orMissing(current.pm10()),
                    current.usAqi(), parseTime(current.time()));
        } catch (JsonParseException e) {
            throw new ApiException(Messages.API_INCOMPLETE, Constants.HTTP_OK_MIN, e);
        }
    }

    private double orMissing(Double value) {
        return value == null ? Constants.MISSING_PARTICLE_VALUE : value;
    }

    private LocalDateTime parseTime(String time) {
        if (time == null) return LocalDateTime.now();
        try {
            return LocalDateTime.parse(time);
        } catch (DateTimeParseException e) {
            return LocalDateTime.now();
        }
    }
}
