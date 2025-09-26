package OtherFiles;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

/**
 * Loads regions from CSV and returns a set of Region objects.
 */
public class CSVLoader {

    public static Set<Region> loadRegions(String csvFilePath) throws IOException {
        Set<Region> regions = new HashSet<>();
        try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
            // Skip header line if present
            String header = br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                String[] cols = line.split(",");
                if (cols.length < 3) continue;
                String cityCode = cols[0].trim();
                String stateCode = cols[1].trim();
                String countryCode = cols[2].trim();
                Region region = new Region(cityCode, stateCode, countryCode);
                regions.add(region);
            }
        }
        return regions;
    }
}
