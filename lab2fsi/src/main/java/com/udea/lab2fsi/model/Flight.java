package com.udea.lab2fsi.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Flight {

    @NotBlank(message = "El número o código del vuelo es obligatorio")
    private String flightNumber;

    @NotNull(message = "El retraso debe especificarse (en minutos)")
    @Min(value = 0, message = "El retraso no puede ser negativo")
    private Double delayMinutes;

    @NotNull(message = "La duración del vuelo debe especificarse (en horas)")
    @Min(value = 0, message = "La duración no puede ser negativa")
    private Double duration;

    @NotNull(message = "Debe indicar si hay asiento de emergencia disponible")
    private Boolean emergencyExitAvailable;

    public Flight() {}

    public Flight(String flightNumber, Double delayMinutes, Double duration, Boolean emergencyExitAvailable) {
        this.flightNumber = flightNumber;
        this.delayMinutes = delayMinutes;
        this.duration = duration;
        this.emergencyExitAvailable = emergencyExitAvailable;
    }

    // Getters y Setters
    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public Double getDelayMinutes() {
        return delayMinutes;
    }

    public void setDelayMinutes(Double delayMinutes) {
        this.delayMinutes = delayMinutes;
    }

    public Double getDuration() {
        return duration;
    }

    public void setDuration(Double duration) {
        this.duration = duration;
    }

    public Boolean getEmergencyExitAvailable() {
        return emergencyExitAvailable;
    }

    public void setEmergencyExitAvailable(Boolean emergencyExitAvailable) {
        this.emergencyExitAvailable = emergencyExitAvailable;
    }
}
