package com.udea.lab2fsi.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class Luggage {

    @NotNull(message = "El peso del equipaje es obligatorio")
    @Min(value = 0, message = "El peso del equipaje no puede ser negativo")
    private Double weight;

    private Boolean allowed = true;

    public Luggage() {}

    public Luggage(Double weight) {
        this.weight = weight;
    }

    // Getters y Setters
    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Boolean getAllowed() {
        return allowed;
    }

    public void setAllowed(Boolean allowed) {
        this.allowed = allowed;
    }
}