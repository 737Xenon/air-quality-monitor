package edu.taylors.airquality.service;

import edu.taylors.airquality.model.Advice;
import edu.taylors.airquality.model.AirQualityLevel;
import edu.taylors.airquality.model.Reading;

/** Everything the dashboard shows for one district and audience group. */
public record AssessmentResult(Reading reading, AirQualityLevel level, Advice advice) {
}
