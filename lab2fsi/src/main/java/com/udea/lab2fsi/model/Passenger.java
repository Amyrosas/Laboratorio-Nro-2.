package com.udea.lab2fsi.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Passenger {

    @NotBlank(message = "El nombre del pasajero es obligatorio")
    private String name;

    @NotNull(message = "La edad es obligatoria")
    @Min(value = 0, message = "La edad no puede ser negativa")
    private Integer age;

    @NotBlank(message = "El nivel de membresía es obligatorio")
    private String membershipLevel; // Basic, Gold, Platinum

    @NotNull(message = "Debe especificar si viaja con niños")
    private Boolean travelingWithChildren;

    @NotBlank(message = "La preferencia de asiento es obligatoria")
    private String seatPreference; // Any, Window, Aisle

    private Boolean priorityCheckIn = false;
    private Boolean eligibleForUpgrade = true;

    public Passenger() {}

    public Passenger(String name, Integer age, String membershipLevel,
                     Boolean travelingWithChildren, String seatPreference) {
        this.name = name;
        this.age = age;
        this.membershipLevel = membershipLevel;
        this.travelingWithChildren = travelingWithChildren;
        this.seatPreference = seatPreference;
    }

    // Getters y Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getMembershipLevel() { return membershipLevel; }
    public void setMembershipLevel(String membershipLevel) { this.membershipLevel = membershipLevel; }

    public Boolean getTravelingWithChildren() { return travelingWithChildren; }
    public void setTravelingWithChildren(Boolean travelingWithChildren) { this.travelingWithChildren = travelingWithChildren; }

    public String getSeatPreference() { return seatPreference; }
    public void setSeatPreference(String seatPreference) { this.seatPreference = seatPreference; }

    public Boolean getPriorityCheckIn() { return priorityCheckIn; }
    public void setPriorityCheckIn(Boolean priorityCheckIn) { this.priorityCheckIn = priorityCheckIn; }

    public Boolean getEligibleForUpgrade() { return eligibleForUpgrade; }
    public void setEligibleForUpgrade(Boolean eligibleForUpgrade) { this.eligibleForUpgrade = eligibleForUpgrade; }
}