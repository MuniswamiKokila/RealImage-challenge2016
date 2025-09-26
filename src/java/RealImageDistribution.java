import OtherFiles.CSVLoader;
import OtherFiles.Distributor;
import OtherFiles.Region;

import java.io.IOException;
import java.util.Scanner;
import java.util.Set;

/**
 * Main program to demonstrate distributor permissions system using Region objects.
 */
public class RealImageDistribution {

    public static void main(String[] args) {
        final String csvFilePath = "cities.csv"; // Adjust path as needed

        Set<Region> allRegions;
        try {
            allRegions = CSVLoader.loadRegions(csvFilePath);
            System.out.println("Loaded " + allRegions.size() + " regions.");
        } catch (IOException e) {
            System.err.println("Error loading CSV: " + e.getMessage());
            return;
        }

        // Example distributors
        Distributor distributor1 = new Distributor("DISTRIBUTOR1", null);
        Distributor distributor2 = new Distributor("DISTRIBUTOR2", distributor1);

        // Add permissions - use real Region objects from allRegions or create new matching ones
        // For demonstration, creating new Region objects directly (replace with real data)

        // DISTRIBUTOR1
        distributor1.addIncludeRegion(new Region("INDIA", "ALL", "ALL")); // example code, adapt as needed
        distributor1.addIncludeRegion(new Region("UNITEDSTATES", "ALL", "ALL"));
        distributor1.addExcludeRegion(new Region("KARNATAKA", "INDIA", "ALL"));
        distributor1.addExcludeRegion(new Region("CHENNAI", "TAMILNADU", "INDIA"));

        // DISTRIBUTOR2
        distributor2.addIncludeRegion(new Region("INDIA", "ALL", "ALL"));
        distributor2.addExcludeRegion(new Region("TAMILNADU", "INDIA", "ALL"));

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("Enter distributor name (or 'exit'):");
                String distributorName = scanner.nextLine().trim();
                if ("exit".equalsIgnoreCase(distributorName)) break;

                Distributor distributor;
                if ("DISTRIBUTOR1".equalsIgnoreCase(distributorName)) distributor = distributor1;
                else if ("DISTRIBUTOR2".equalsIgnoreCase(distributorName)) distributor = distributor2;
                else {
                    System.out.println("Unknown distributor. Try again.");
                    continue;
                }

                System.out.println("Enter region city code:");
                String cityCode = scanner.nextLine().trim().toUpperCase();
                System.out.println("Enter region state code:");
                String stateCode = scanner.nextLine().trim().toUpperCase();
                System.out.println("Enter region country code:");
                String countryCode = scanner.nextLine().trim().toUpperCase();

                Region queryRegion = new Region(cityCode, stateCode, countryCode);

                if (!allRegions.contains(queryRegion)) {
                    System.out.println("Region not found in dataset.");
                    continue;
                }

                boolean allowed = distributor.canDistribute(queryRegion);
                System.out.printf("Distribution permission for %s in %s: %s%n",
                        distributor.getName(), queryRegion.getFullCode(), allowed ? "YES" : "NO");
            }
        }
    }
}
