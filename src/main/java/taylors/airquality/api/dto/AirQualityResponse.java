package taylors.airquality.api.dto;

import com.google.gson.annotations.SerializedName;

/** Shape of the Open-Meteo air-quality JSON response; fields are null when absent. */
public record AirQualityResponse(Current current) {

    /** The "current" block of the response.
     * @param usAqi
     * @param time
     * @param pm25
     * @param pm10*/
    public record Current(String time, Double pm10, @SerializedName("pm2_5") Double pm25,
                          @SerializedName("us_aqi") Integer usAqi) {
    }
}
