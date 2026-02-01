package ro.scolalainformala.java.interfaces;

import ro.scolalainformala.java.models.DeliveryPackage;

import java.util.List;

public interface PackageLoader {
    List<DeliveryPackage> load();
}
