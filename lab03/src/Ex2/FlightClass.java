package Ex2;

public enum FlightClass {
    TOURISTIC("T"),
    EXECUTIVE("E");

    private final String name;

    FlightClass(String name) {
        this.name = name;
    }

     String getName() {
        return name;
    }

}
