package OtherFiles;

import java.util.HashSet;
import java.util.Set;

/**
 * Distributor class with INCLUDE and EXCLUDE permissions represented by Region objects.
 * Supports hierarchical nested distributor structure.
 */
public class Distributor {
    private final String name;
    private final Distributor parent;
    private final Set<Region> includeRegions = new HashSet<>();
    private final Set<Region> excludeRegions = new HashSet<>();

    public Distributor(String name, Distributor parent) {
        this.name = name;
        this.parent = parent;
    }

    public void addIncludeRegion(Region region) {
        includeRegions.add(region);
    }

    public void addExcludeRegion(Region region) {
        excludeRegions.add(region);
    }

    public boolean canDistribute(Region region) {
        // Check parent's permission first
        if (parent != null && !parent.canDistribute(region)) {
            return false;
        }
        // Check exclude region
        if (excludeRegions.contains(region)) {
            return false;
        }
        // Check include region
        return includeRegions.contains(region);
    }

    public String getName() {
        return name;
    }
}
