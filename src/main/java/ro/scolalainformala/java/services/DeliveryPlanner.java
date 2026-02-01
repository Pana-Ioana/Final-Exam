package ro.scolalainformala.java.services;

import ro.scolalainformala.java.models.DeliveryGroup;
import ro.scolalainformala.java.models.DeliveryGroupKey;
import ro.scolalainformala.java.models.DeliveryPackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class DeliveryPlanner {

    public static class Totals {
        private final double totalPackagesValue;
        private final double totalRevenue;

        public Totals(double totalPackagesValue, double totalRevenue) {
            this.totalPackagesValue = totalPackagesValue;
            this.totalRevenue = totalRevenue;
        }

        public double getTotalPackagesValue() { return totalPackagesValue; }
        public double getTotalRevenue() { return totalRevenue; }
    }

    private double totalValue;
    private double totalRevenue;

    public Totals deliver(List<DeliveryPackage> packages) {
        totalValue = 0;
        totalRevenue = 0;

        if (packages == null || packages.isEmpty()) {
            return new Totals(0, 0);
        }

        Map<DeliveryGroupKey, List<DeliveryPackage>> grouped =
                packages.stream().collect(Collectors.groupingBy(p ->
                        new DeliveryGroupKey(p.getTargetLocation(), p.getDeliveryDate())
                ));

        List<DeliveryGroup> groups =
                grouped.entrySet().stream()
                        .map(e -> buildGroup(e.getKey(), e.getValue()))
                        .sorted(Comparator.comparing(DeliveryGroup::getDate)
                                .thenComparing(DeliveryGroup::getLocation))
                        .collect(Collectors.toList());

        FixedPricePolicy policy = new FixedPricePolicy();

        List<Thread> threads = new ArrayList<>();

        for (DeliveryGroup g : groups) {
            Thread t = new Thread(new DeliveryTask(g, this, policy));
            t.start();
            threads.add(t);
        }

        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        }

        return new Totals(totalValue, totalRevenue);
    }

    public synchronized void addTotals(double value, double revenue) {
        totalValue += value;
        totalRevenue += revenue;
    }

    private DeliveryGroup buildGroup(DeliveryGroupKey key, List<DeliveryPackage> list) {
        Set<Integer> distances = new HashSet<>();
        for (DeliveryPackage p : list) {
            distances.add(p.getTargetDistance());
        }

        if (distances.size() != 1) {
            throw new IllegalArgumentException(key.getLocation() + " " + key.getDate());
        }

        int distance = distances.iterator().next();
        return new DeliveryGroup(key.getLocation(), key.getDate(), distance, list);
    }
}
