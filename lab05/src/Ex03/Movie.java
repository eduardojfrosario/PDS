package Ex03;

import java.util.List;

public class Movie {
    private final String title;
    private final int year;
    private final Person director;
    private final Person writer;
    private final String series;
    private final List<Person> cast;
    private final List<Place> locations;
    private final List<String> languages;
    private final List<String> genres;
    private final boolean isTelevision;
    private final boolean isNetflix;
    private final boolean isIndependent;

    public static class MovieBuilder {
        private final String title;
        private final int year;
        private Person director;
        private Person writer;
        private String series;
        private List<Person> cast;
        private List<Place> locations;
        private List<String> languages;
        private List<String> genres;
        private boolean isTelevision;
        private boolean isNetflix;
        private boolean isIndependent;

        public MovieBuilder(String title, int year) {
            this.title = title;
            this.year = year;
        }

        public MovieBuilder setDirector(Person director) {
            this.director = director;
            return this;
        }

        public MovieBuilder setWriter(Person writer) {
            this.writer = writer;
            return this;
        }

        public MovieBuilder setSeries(String series) {
            this.series = series;
            return this;
        }

        public MovieBuilder setCast(List<Person> cast) {
            this.cast = cast;
            return this;
        }

        public MovieBuilder setLocations(List<Place> locations) {
            this.locations = locations;
            return this;
        }

        public MovieBuilder setLanguages(List<String> languages) {
            this.languages = languages;
            return this;
        }

        public MovieBuilder setGenres(List<String> genres) {
            this.genres = genres;
            return this;
        }

        public MovieBuilder setTelevision(boolean television) {
            isTelevision = television;
            return this;
        }

        public MovieBuilder setNetflix(boolean netflix) {
            isNetflix = netflix;
            return this;
        }

        public MovieBuilder setIndependent(boolean independent) {
            isIndependent = independent;
            return this;
        }

        public Movie build() {
            return new Movie(this);
        }
    }

    public Movie(MovieBuilder mb) {
        this.title = mb.title;
        this.year = mb.year;
        this.director = mb.director;
        this.writer = mb.writer;
        this.series = mb.series;
        this.cast = mb.cast;
        this.locations = mb.locations;
        this.languages = mb.languages;
        this.genres = mb.genres;
        this.isTelevision = mb.isTelevision;
        this.isNetflix = mb.isNetflix;
        this.isIndependent = mb.isIndependent;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "title='" + title + '\'' +
                ", year=" + year +
                ", director=" + director +
                ", writer=" + writer +
                ", series='" + series + '\'' +
                ", cast=" + cast +
                ", locations=" + locations +
                ", languages=" + languages +
                ", genres=" + genres +
                ", isTelevision=" + isTelevision +
                ", isNetflix=" + isNetflix +
                ", isIndependent=" + isIndependent +
                '}';
    }
}
