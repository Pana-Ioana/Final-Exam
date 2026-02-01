package ro.scolalainformala.java.abstracts;

import ro.scolalainformala.java.interfaces.PackageLoader;
import ro.scolalainformala.java.models.DeliveryPackage;

import java.time.LocalDate;

public abstract class APackageLoader implements PackageLoader {
    protected DeliveryPackage parseLine(String line, int lineNumber) {
        String[] tokens = line.split(",");
        if (tokens.length != 4) {
            System.err.println("Invalid line at " + lineNumber + ": " + line);
            return null;
        }
        DeliveryPackage deliveryPackage = new DeliveryPackage();
        try {
            deliveryPackage.setTargetLocation(tokens[0].trim());
            deliveryPackage.setTargetDistance(Integer.parseInt(tokens[1].trim()));
            deliveryPackage.setPackageValue(Double.parseDouble(tokens[2].trim()));
            deliveryPackage.setDeliveryDate(LocalDate.parse(tokens[3].trim()));
        } catch (Exception e) {
            System.err.println("Error parsing line at " + lineNumber + ": " + line);
            return null;
        }
        return deliveryPackage;
    }
}
