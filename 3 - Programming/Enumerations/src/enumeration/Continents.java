package enumeration;

// https://www.worldatlas.com/continents
public enum Continents {
    NORTH_AMERICA(23, "24,709,000 km2"),
    SOUTH_AMERICA(12, "17,840,000 km2"),
    EUROPE(50, "10,180,000 km2"),
    AFRICA(54, "30,370,000 km2"),
    ASIA(48, "44,579,000 km2"),
    OCEANIA(14, "8,525,989 km2"),
    ANTARCTICA(0, "	14,200,000 km2"); // If we are going to add more elements, we have to close with ";"
    
    private final int countries; // Since this attribute is private then it is encapsulated
    private final String area;
    
    // This constructor will be associated with each of the elements of our enumeration
    Continents(int countries, String area) {
        this.countries = countries;
        this.area = area;
    }
    
    public int getCountries() {
        return this.countries;
    }
    
    public String getArea() {
        return this.area;
    }
}
