package Ex03;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Sample data
        Person director = new Person("Christopher", "Nolan", 54);
        Person writer = new Person("Jonathan", "Nolan", 48);
        List<Person> cast = Arrays.asList(new Person("Leonardo", "DiCaprio", 50), new Person("Joseph", "Gordon-Levitt", 44));
        List<Place> locations = Arrays.asList(new Place("USA", "Los Angeles"), new Place("France", "Paris"));
        List<String> languages = Arrays.asList("English", "French");
        List<String> genres = Arrays.asList("Sci-Fi", "Thriller");

        // Creating a Movie object using the Builder pattern
        Movie movie = new Movie.MovieBuilder("Inception", 2010)
                .setDirector(director)
                .setWriter(writer)
                .setCast(cast)
                .setLocations(locations)
                .setLanguages(languages)
                .setGenres(genres)
                .setNetflix(false)
                .setTelevision(false)
                .setIndependent(false)
                .build();

        System.out.println(movie);
    }
}

