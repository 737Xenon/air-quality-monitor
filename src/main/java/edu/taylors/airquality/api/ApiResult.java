package edu.taylors.airquality.api;

import java.util.Optional;
import java.util.function.Function;

/** Outcome of an API call: fresh data, stale (last known) data, or a failure with a message. */
public final class ApiResult<T> {
    private final T value;
    private final String message;
    private final boolean stale;

    private ApiResult(T value, String message, boolean stale) {
        this.value = value;
        this.message = message == null ? "" : message;
        this.stale = stale;
    }

    /** A successful call carrying fresh data. */
    public static <T> ApiResult<T> success(T value) {
        return new ApiResult<>(value, "", false);
    }

    /** A degraded result carrying last known data and an explanation. */
    public static <T> ApiResult<T> stale(T value, String message) {
        return new ApiResult<>(value, message, true);
    }

    /** A failed call with a user-friendly message and no data. */
    public static <T> ApiResult<T> failure(String message) {
        return new ApiResult<>(null, message, false);
    }

    /** The data, if any. */
    public Optional<T> getValue() {
        return Optional.ofNullable(value);
    }

    /** The user-friendly message (empty on success). */
    public String getMessage() {
        return message;
    }

    /** True when fresh data is present. */
    public boolean isSuccess() {
        return value != null && !stale;
    }

    /** True when the data is the last known value rather than fresh. */
    public boolean isStale() {
        return stale;
    }

    /** True when no data is present. */
    public boolean isFailure() {
        return value == null;
    }

    /** Transforms the data while keeping the freshness and message. */
    public <R> ApiResult<R> map(Function<T, R> mapper) {
        if (value == null) return new ApiResult<>(null, message, false);
        return new ApiResult<>(mapper.apply(value), message, stale);
    }
}
