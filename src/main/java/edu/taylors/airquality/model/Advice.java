package edu.taylors.airquality.model;

/** Activity advice for one audience group at one air-quality level. */
public record Advice(String text, boolean outdoorsOk) {
}
