package taylors.airquality.api;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import taylors.airquality.TestData;
import taylors.airquality.model.AirQualityReading;
import taylors.airquality.util.Constants;
import taylors.airquality.util.Messages;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.LocalDateTime;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OpenMeteoAirQualityClientTest {
    private static final String VALID_JSON =
            "{\"current\":{\"time\":\"2026-11-07T08:00\",\"pm10\":48.2,\"pm2_5\":31.5,\"us_aqi\":96}}";
    private static final String MISSING_AQI_JSON =
            "{\"current\":{\"time\":\"2026-11-07T08:00\",\"pm10\":48.2,\"pm2_5\":31.5}}";
    private static final String NOT_JSON = "<html>Bad gateway</html>";
    private static final int STATUS_OK = 200;
    private static final int STATUS_BAD_REQUEST = 400;
    private static final int STATUS_NOT_FOUND = 404;
    private static final int STATUS_SERVER_ERROR = 500;
    private static final Duration NORMAL_TIMEOUT = Duration.ofSeconds(5);
    private static final Duration SHORT_TIMEOUT = Duration.ofMillis(300);
    private static final long SLOW_RESPONSE_MILLIS = 1500;
    private static final double TOLERANCE = 0.0001;

    private HttpServer server;
    private volatile int status;
    private volatile String body;
    private volatile long delayMillis;
    private volatile String lastQuery;

    @BeforeEach
    void startServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), 0), 0);
        server.createContext("/", this::respond);
        server.start();
        status = STATUS_OK;
        body = VALID_JSON;
        delayMillis = 0;
    }

    @AfterEach
    void stopServer() {
        server.stop(0);
    }

    private void respond(HttpExchange exchange) throws IOException {
        lastQuery = exchange.getRequestURI().getQuery();
        pause(delayMillis);
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) {
            out.write(bytes);
        }
    }

    private static void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private OpenMeteoAirQualityClient client() {
        return clientWithTimeout(NORMAL_TIMEOUT);
    }

    private OpenMeteoAirQualityClient clientWithTimeout(Duration timeout) {
        String url = "http://127.0.0.1:" + server.getAddress().getPort() + "/v1/air-quality";
        return new OpenMeteoAirQualityClient(url, timeout);
    }

    private ApiException failure() {
        return assertThrows(ApiException.class, () -> client().fetchReading(TestData.CENTRAL));
    }

    @Test
    void fetchReading_status200_returnsParsedReading() throws ApiException {
        AirQualityReading reading = client().fetchReading(TestData.CENTRAL);
        assertAll(
                () -> assertEquals(96, reading.getAqi()),
                () -> assertEquals(31.5, reading.getPm25(), TOLERANCE),
                () -> assertEquals(48.2, reading.getPm10(), TOLERANCE),
                () -> assertEquals(LocalDateTime.of(2026, 11, 7, 8, 0), reading.getTimestamp()),
                () -> assertEquals(TestData.CENTRAL, reading.getDistrict()));
    }

    @Test
    void fetchReading_status404_throwsFriendlyApiException() {
        status = STATUS_NOT_FOUND;
        ApiException error = failure();
        assertAll(
                () -> assertEquals(STATUS_NOT_FOUND, error.getStatusCode()),
                () -> assertEquals(Messages.API_NOT_FOUND, error.getMessage()));
    }

    @Test
    void fetchReading_status500_throwsFriendlyApiException() {
        status = STATUS_SERVER_ERROR;
        ApiException error = failure();
        assertAll(
                () -> assertEquals(STATUS_SERVER_ERROR, error.getStatusCode()),
                () -> assertEquals(Messages.API_SERVER_PROBLEM, error.getMessage()));
    }

    @Test
    void fetchReading_timeout_throwsUnreachableWithoutStatus() {
        delayMillis = SLOW_RESPONSE_MILLIS;
        OpenMeteoAirQualityClient impatient = clientWithTimeout(SHORT_TIMEOUT);
        ApiException error = assertThrows(ApiException.class, () -> impatient.fetchReading(TestData.CENTRAL));
        assertAll(
                () -> assertEquals(Messages.API_UNREACHABLE, error.getMessage()),
                () -> assertEquals(Constants.NO_HTTP_STATUS, error.getStatusCode()));
    }

    @Test
    void fetchReading_missingUsAqiField_throwsIncompleteData() {
        body = MISSING_AQI_JSON;
        assertEquals(Messages.API_INCOMPLETE, failure().getMessage());
    }

    @Test
    void fetchReading_malformedJson_throwsIncompleteDataWithoutRawParserError() {
        body = NOT_JSON;
        assertEquals(Messages.API_INCOMPLETE, failure().getMessage());
    }

    @Test
    void fetchReading_anyDistrict_sendsCoordinatesAndRequestedFields() throws ApiException {
        client().fetchReading(TestData.CENTRAL);
        assertAll(
                () -> assertTrue(lastQuery.contains("latitude=3.1")),
                () -> assertTrue(lastQuery.contains("longitude=101.6")),
                () -> assertTrue(lastQuery.contains("us_aqi")),
                () -> assertFalse(lastQuery.contains(",,")));
    }

}
