package com.musicstore.models;

/**
 * Simple class to show another model (not required heavily).
 */
public class Artist {
    private String name;

    public Artist(String name) { this.name = name; }

    public String getName() { return name; }

    @Override
    public String toString() { return name; }
}
