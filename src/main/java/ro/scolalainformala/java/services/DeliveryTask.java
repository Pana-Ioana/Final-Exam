package ro.scolalainformala.java.services;

import ro.scolalainformala.java.models.DeliveryGroup;
import ro.scolalainformala.java.models.DeliveryPackage;

public class DeliveryTask implements Runnable {

    private final DeliveryGroup group;
    private final DeliveryPlanner planner;
    private final FixedPricePolicy policy;

    public DeliveryTask(DeliveryGroup group, DeliveryPlanner planner, FixedPricePolicy policy) {
        this.group = group;
        this.planner = planner;
        this.policy = policy;
    }

    @Override
    public void run() {
        System.out.println("[Delivering for " + group.getLocation() + " and date " + group.getDate() +
                " in " + group.getDistance() + " km>]");
        System.out.println("--------------------------------------------------\n");

        try {
            Thread.sleep((long) (group.getDistance() * 1000L));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        double groupValue = 0;
        for (DeliveryPackage p : group.getPackages()) {
            groupValue += p.getPackageValue();
        }

        double groupRevenue = policy.computeRevenue(group);

        planner.addTotals(groupValue, groupRevenue);
    }
}
