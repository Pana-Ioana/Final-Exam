package ro.scolalainformala.java.interfaces;

import ro.scolalainformala.java.models.DeliveryGroup;

public interface DeliveryRevenuePolicy {
    double computeRevenue(DeliveryGroup group);
}
