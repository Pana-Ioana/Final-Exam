package ro.scolalainformala.java.services;

import ro.scolalainformala.java.interfaces.DeliveryRevenuePolicy;
import ro.scolalainformala.java.models.DeliveryGroup;

public class FixedPricePolicy implements DeliveryRevenuePolicy {
    @Override
    public double computeRevenue(DeliveryGroup group) {
        return group.getDistance();
    }
}
