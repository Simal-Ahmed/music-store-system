package com.musicstore.models;

/**
 * Superclass to demonstrate inheritance.
 */
public class Item {
    private int id;
    private String title;
    private double price;

    // Constructor
    public Item(int id, String title, double price) {
        this.id = id;
        this.title = title;
        this.price = price;
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public double getPrice() { return price; }

    // Basic toString (will be overridden in subclass)
    @Override
    public String toString() {
        return id + " | " + title + " | ₹" + price;
    }
}
