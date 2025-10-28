package com.udea.lab2fsi.model;

public class FlightResponse {

    private String message;
    private boolean upgradeToBusiness;
    private boolean eligibleForUpgrade;
    private boolean priorityCheckIn;
    private int discountPercent;
    private double discount;
    private boolean emergencySeatAssigned;
    private int compensation;
    private int extraPoints;
    private int loyaltyPoints;
    private boolean vipLoungeAccess;

    public FlightResponse() {
        this.message = "";
        this.discountPercent = 0;
        this.discount = 0.0;
        this.compensation = 0;
        this.extraPoints = 0;
        this.loyaltyPoints = 0;
        this.upgradeToBusiness = false;
        this.eligibleForUpgrade = true;
        this.priorityCheckIn = false;
        this.vipLoungeAccess = false;
        this.emergencySeatAssigned = false;
    }

    // ------------------- Getters y Setters -------------------

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public boolean isUpgradeToBusiness() { return upgradeToBusiness; }
    public void setUpgradeToBusiness(boolean upgradeToBusiness) {
        this.upgradeToBusiness = upgradeToBusiness;
        this.eligibleForUpgrade = upgradeToBusiness; // sincroniza ambas banderas
    }

    public boolean isEligibleForUpgrade() { return eligibleForUpgrade; }
    public void setEligibleForUpgrade(boolean eligibleForUpgrade) {
        this.eligibleForUpgrade = eligibleForUpgrade;
        this.upgradeToBusiness = eligibleForUpgrade;
    }

    public boolean isPriorityCheckIn() { return priorityCheckIn; }
    public void setPriorityCheckIn(boolean priorityCheckIn) { this.priorityCheckIn = priorityCheckIn; }

    public int getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(int discountPercent) {
        this.discountPercent = discountPercent;
        this.discount = discountPercent;
    }

    public double getDiscount() { return discount; }
    public void setDiscount(double discount) {
        this.discount = discount;
        this.discountPercent = (int) discount;
    }

    public boolean isEmergencySeatAssigned() { return emergencySeatAssigned; }
    public void setEmergencySeatAssigned(boolean emergencySeatAssigned) { this.emergencySeatAssigned = emergencySeatAssigned; }

    public int getCompensation() { return compensation; }
    public void setCompensation(int compensation) { this.compensation = compensation; }

    public int getExtraPoints() { return extraPoints; }
    public void setExtraPoints(int extraPoints) {
        this.extraPoints = extraPoints;
        this.loyaltyPoints = extraPoints;
    }

    public int getLoyaltyPoints() { return loyaltyPoints; }
    public void setLoyaltyPoints(int loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
        this.extraPoints = loyaltyPoints;
    }

    public boolean isVipLoungeAccess() { return vipLoungeAccess; }
    public void setVipLoungeAccess(boolean vipLoungeAccess) { this.vipLoungeAccess = vipLoungeAccess; }

    // ------------------- toString -------------------
    @Override
    public String toString() {
        return "FlightResponse{" +
                "message='" + message + '\'' +
                ", upgradeToBusiness=" + upgradeToBusiness +
                ", eligibleForUpgrade=" + eligibleForUpgrade +
                ", priorityCheckIn=" + priorityCheckIn +
                ", discountPercent=" + discountPercent +
                ", emergencySeatAssigned=" + emergencySeatAssigned +
                ", compensation=" + compensation +
                ", extraPoints=" + extraPoints +
                ", loyaltyPoints=" + loyaltyPoints +
                ", vipLoungeAccess=" + vipLoungeAccess +
                '}';
    }
}