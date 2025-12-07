package com.musicstore.models;

/**
 * Album extends Item to show inheritance.
 */
public class Album extends Item {
    private String artist;
    private String genre;

    // Constructor (uses superclass constructor)
    public Album(int id, String title, String artist, String genre, double price) {
        super(id, title, price);
        this.artist = artist;
        this.genre = genre;
    }

    public String getArtist() { return artist; }
    public String getGenre() { return genre; }

    // Method overriding of toString to show album details
    @Override
    public String toString() {
        return String.format("%d | %s | %s | %s | ₹%.2f",
                getId(), getTitle(), artist, genre, getPrice());
    }
}
