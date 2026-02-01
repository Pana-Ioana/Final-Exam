package ro.scolalainformala.java.io;

import ro.scolalainformala.java.abstracts.APackageLoader;
import ro.scolalainformala.java.models.DeliveryPackage;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CsvLoader extends APackageLoader {
    @Override
    public List<DeliveryPackage> load() {
        List<DeliveryPackage> packages = new ArrayList<>();
        String resourcePath = "src/main/resources/packages.txt";
        File file = new File(resourcePath);

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                DeliveryPackage deliveryPackage = parseLine(line, lineNumber);
                packages.add(deliveryPackage);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error loading packages from file: " + resourcePath, e);
        }

        return packages;
    }
}
