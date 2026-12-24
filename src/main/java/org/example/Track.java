package org.example;
public class Track {
    private final String title;
    private final String artist;
    private final int durationInSeconds;

    public Track(String title, String artist, int durationInSeconds) {
        this.title = title;
        this.artist = artist;
        this.durationInSeconds = durationInSeconds;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getDurationInSeconds() {
        return durationInSeconds;
    }

    @Override
    public String toString() {
        return artist + " - " + title + " (" + durationInSeconds + " сек.)";
    }
}