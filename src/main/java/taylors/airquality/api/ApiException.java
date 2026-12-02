package taylors.airquality.api;

/** Failure of an air-quality API call, carrying the HTTP status (0 when there was no response). */
public class ApiException extends Exception {
    private final int statusCode;

    /** Creates an exception for a response with the given status. */
    public ApiException(String message, int statusCode) {
        super(message);
        this.statusCode = statusCode;
    }

    /** Creates an exception caused by a lower-level problem. */
    public ApiException(String message, int statusCode, Throwable cause) {
        super(message, cause);
        this.statusCode = statusCode;
    }

    /** HTTP status code, or 0 when no response was received. */
    public int getStatusCode() {
        return statusCode;
    }
}
