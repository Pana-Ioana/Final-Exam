package ro.scolalainformala.java.program;

import ro.scolalainformala.java.io.CsvLoader;
import ro.scolalainformala.java.models.DeliveryPackage;
import ro.scolalainformala.java.services.DeliveryPlanner;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        CsvLoader loader = new CsvLoader();
        List<DeliveryPackage> packages = loader.load();

        DeliveryPlanner planner = new DeliveryPlanner();
        DeliveryPlanner.Totals totals = planner.deliver(packages);

        System.out.println("TOTAL VALUE: " + totals.getTotalPackagesValue());
        System.out.println("TOTAL REVENUE: " + totals.getTotalRevenue());
    }
}