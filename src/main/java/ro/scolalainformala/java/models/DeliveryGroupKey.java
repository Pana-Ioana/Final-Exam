package ro.scolalainformala.java.models;

import java.time.LocalDate;
import java.util.Objects;

public class DeliveryGroupKey {
    private String location;
    private LocalDate date;

    public DeliveryGroupKey(String targetLocation, LocalDate deliveryDate) {
        this.location = targetLocation;
        this.date = deliveryDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DeliveryGroupKey that = (DeliveryGroupKey) o;
        return Objects.equals(location, that.location) && Objects.equals(date, that.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(location, date);
    }

    public String getLocation() {
        return location;
    }

    public LocalDate getDate() {
        return date;
    }
}
