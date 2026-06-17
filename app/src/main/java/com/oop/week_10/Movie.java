package com.oop.week_10;

public class Movie {
    private String title;
    private Integer year;
    private String genre;
    private String posterResource;

    public Movie(String title, Integer year, String genre, String posterResource) {
        this.title = (title == null || title.isEmpty()) ? "No Title" : title;

        if (year != null) {
            int absoluteYear = Math.abs(year);
            this.year = (absoluteYear < 1888 || absoluteYear > 2030) ? null : absoluteYear;
        } else {
            this.year = null;
        }

        this.genre = (genre == null || genre.isEmpty()) ? "No Genre" : genre;
        this.posterResource = (posterResource == null || posterResource.isEmpty()) ? "No Poster" : posterResource;
    }

    public String getTitle() { return title; }
    public Integer getYear() { return year; }
    public String getGenre() { return genre; }
    public String getPosterResource() { return posterResource; }
}