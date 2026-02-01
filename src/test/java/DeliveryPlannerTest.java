import org.junit.Test;
import ro.scolalainformala.java.models.DeliveryPackage;
import ro.scolalainformala.java.services.DeliveryPlanner;

import java.time.LocalDate;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

public class DeliveryPlannerTest {
    @Test
    public void deliverComputesTotals() {
        DeliveryPlanner planner = new DeliveryPlanner();

        List<DeliveryPackage> data = List.of(
                new DeliveryPackage("Apahida", 0, 100, LocalDate.of(2017, 9, 1)),
                new DeliveryPackage("Apahida", 0, 200, LocalDate.of(2017, 9, 1)),
                new DeliveryPackage("Floresti", 0, 50,  LocalDate.of(2017, 9, 1))
        );

        DeliveryPlanner.Totals totals = planner.deliver(data);

        assertEquals(350.0, totals.getTotalPackagesValue(), 0);
        assertEquals(0.0, totals.getTotalRevenue(), 0);
    }

    @Test
    public void deliverEmptyList() {
        DeliveryPlanner planner = new DeliveryPlanner();

        List<DeliveryPackage> data = List.of();

        DeliveryPlanner.Totals totals = planner.deliver(data);

        assertEquals(0.0, totals.getTotalPackagesValue(), 0);
        assertEquals(0.0, totals.getTotalRevenue(), 0);
    }

    @Test
    public void deliverNullList() {
        DeliveryPlanner planner = new DeliveryPlanner();

        DeliveryPlanner.Totals totals = planner.deliver(null);

        assertEquals(0.0, totals.getTotalPackagesValue(), 0);
        assertEquals(0.0, totals.getTotalRevenue(), 0);
    }

    @Test
    public void deliverSinglePackage() {
        DeliveryPlanner planner = new DeliveryPlanner();

        List<DeliveryPackage> data = List.of(
                new DeliveryPackage("Cluj-Napoca", 10, 150, LocalDate.of(2023, 3, 15))
        );

        DeliveryPlanner.Totals totals = planner.deliver(data);

        assertEquals(150.0, totals.getTotalPackagesValue(), 0);
        assertEquals(10.0, totals.getTotalRevenue(), 0);
    }

    @Test
    public void deliverMultipleGroups() {
        DeliveryPlanner planner = new DeliveryPlanner();

        List<DeliveryPackage> data = List.of(
                new DeliveryPackage("Cluj-Napoca", 10, 100, LocalDate.of(2023, 3, 15)),
                new DeliveryPackage("Cluj-Napoca", 10, 200, LocalDate.of(2023, 3, 15)),
                new DeliveryPackage("Bucharest", 50, 300, LocalDate.of(2023, 3, 16)),
                new DeliveryPackage("Bucharest", 50, 400, LocalDate.of(2023, 3, 16))
        );

        DeliveryPlanner.Totals totals = planner.deliver(data);

        assertEquals(1000.0, totals.getTotalPackagesValue(), 0);
        assertEquals(60.0, totals.getTotalRevenue(), 0);
    }

    @Test
    public void deliverNegativeDistance() {
        DeliveryPlanner planner = new DeliveryPlanner();

        List<DeliveryPackage> data = List.of(
                new DeliveryPackage("ErrorCity", -20, 100, LocalDate.of(2024, 6, 1))
        );

        DeliveryPlanner.Totals totals = planner.deliver(data);

        assertNotEquals(100.0, totals.getTotalPackagesValue(), 0);
        assertNotEquals(-20.0, totals.getTotalRevenue(), 0);
    }

    @Test
    public void deliverZeroValuePackages() {
        DeliveryPlanner planner = new DeliveryPlanner();

        List<DeliveryPackage> data = List.of(
                new DeliveryPackage("Nowhere", 15, 0, LocalDate.of(2024, 7, 1)),
                new DeliveryPackage("Nowhere", 15, 0, LocalDate.of(2024, 7, 1))
        );

        DeliveryPlanner.Totals totals = planner.deliver(data);

        assertEquals(0.0, totals.getTotalPackagesValue(), 0);
        assertEquals(15.0, totals.getTotalRevenue(), 0);
    }

}
