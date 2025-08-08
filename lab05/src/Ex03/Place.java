package Ex03;

public class Place {
    private String country;
    private String city;

    public Place(String coutry, String city) {
        this.country = coutry;
        this.city = city;
    }

    @Override
    public String toString() {
        return "Place{" +
                "country='" + country + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
