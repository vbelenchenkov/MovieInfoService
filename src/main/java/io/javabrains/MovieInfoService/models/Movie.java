package io.javabrains.MovieInfoService.models;

public class Movie {
    private String movieId;
    private String name;

    public String getMovieId() {
        return movieId;
    }

    public void setMovieId(String movieId) {
        this.movieId = movieId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Movie(String name, String movieId) {
        this.name = name;
        this.movieId = movieId;
    }
}
