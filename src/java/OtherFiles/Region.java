package OtherFiles;
import java.util.Objects;

/**
 * Represents a geographical region composed of city, state, and country codes.
 * Implements equals and hashCode so it can be used in collections and comparisons.
 */
public class Region {
    private final String cityCode;
    private final String stateCode;
    private final String countryCode;

    public Region(String cityCode, String stateCode, String countryCode) {
        this.cityCode = cityCode;
        this.stateCode = stateCode;
        this.countryCode = countryCode;
    }

    public String getCityCode() {
        return cityCode;
    }

    public String getStateCode() {
        return stateCode;
    }

    public String getCountryCode() {
        return countryCode;
    }

    /**
     * Returns full region code in format CITY-STATE-COUNTRY
     */
    public String getFullCode() {
        return cityCode + "-" + stateCode + "-" + countryCode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Region)) return false;
        Region region = (Region) o;
        return cityCode.equals(region.cityCode) &&
                stateCode.equals(region.stateCode) &&
                countryCode.equals(region.countryCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cityCode, stateCode, countryCode);
    }

    @Override
    public String toString() {
        return getFullCode();
    }
}

