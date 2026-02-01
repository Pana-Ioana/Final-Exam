package ro.scolalainformala.java.models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DeliveryGroup {
    private String location;
    private LocalDate date;
    private final double distance;
    private List<DeliveryPackage> packages = new ArrayList<>();

    public DeliveryGroup(String location, LocalDate date, double distance, List<DeliveryPackage> packages) {
        this.location = location;
        this.date = date;
        this.distance = distance;
        this.packages = packages;
    }

    public double getGroupValue(){
        double sum = 0;
        for(DeliveryPackage dp : packages){
            sum += dp.getPackageValue();
        }
        return sum;
    }

    public String getLocation() {
        return location;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getDistance() {
        return distance;
    }

    public List<DeliveryPackage> getPackages() {
        return packages;
    }
}
