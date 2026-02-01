import org.junit.Test;
import ro.scolalainformala.java.models.DeliveryGroup;
import ro.scolalainformala.java.services.FixedPricePolicy;

import java.time.LocalDate;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

public class FixedPricePolicyTest {
    DeliveryGroup g = new DeliveryGroup("Turda", LocalDate.of(2017, 9, 1), 29, List.of());
    FixedPricePolicy policy = new FixedPricePolicy();

    @Test
    public void revenueEqualsDistance() {
        double revenue = policy.computeRevenue(g);
        assertEquals(29.0, revenue, 0);
    }

    @Test
    public void revenueNotEqualsPackageValue() {
        double revenue = policy.computeRevenue(g);
        assertNotEquals(0.0, revenue, 0);
    }

    @Test
    public void revenueWithPackages() {
        DeliveryGroup g2 = new DeliveryGroup("Cluj", LocalDate.of(2022, 5, 10), 15,
                List.of());
        double revenue = policy.computeRevenue(g2);
        assertEquals(15.0, revenue, 0);
    }

    @Test
    public void revenueZeroDistance() {
        DeliveryGroup g3 = new DeliveryGroup("Local", LocalDate.of(2023, 1, 1), 0,
                List.of());
        double revenue = policy.computeRevenue(g3);
        assertEquals(0.0, revenue, 0);
    }

    @Test
    public void revenueNegativeDistance() {
        DeliveryGroup g4 = new DeliveryGroup("ErrorCity", LocalDate.of(2024, 1, 1), -10,
                List.of());
        double revenue = policy.computeRevenue(g4);
        assertEquals(-10.0, revenue, 0);
    }

    @Test
    public void revenueLargeDistance() {
        DeliveryGroup g5 = new DeliveryGroup("FarAway", LocalDate.of(2025, 12, 31), 10000,
                List.of());
        double revenue = policy.computeRevenue(g5);
        assertEquals(10000.0, revenue, 0);
    }

}
