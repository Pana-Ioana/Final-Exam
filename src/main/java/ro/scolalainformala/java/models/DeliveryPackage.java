package ro.scolalainformala.java.models;

import java.time.LocalDate;

public class DeliveryPackage {
    private String targetLocation;
    private int targetDistance;
    private double packageValue;
    private LocalDate deliveryDate;

    public DeliveryPackage(String targetLocation, int targetDistance, double packageValue, LocalDate deliveryDate) {
        this.targetLocation = targetLocation;
        this.targetDistance = targetDistance;
        this.packageValue = packageValue;
        this.deliveryDate = deliveryDate;
    }
    public DeliveryPackage() {
    }

    public double getPackageValue() {
        return packageValue;
    }

    public void setTargetLocation(String targetLocation) {
        this.targetLocation = targetLocation;
    }

    public void setTargetDistance(int targetDistance) {
        this.targetDistance = targetDistance;
    }

    public void setPackageValue(double packageValue) {
        this.packageValue = packageValue;
    }

    public void setDeliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getTargetLocation() {
        return targetLocation;
    }

    public int getTargetDistance() {
        return targetDistance;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }
}
