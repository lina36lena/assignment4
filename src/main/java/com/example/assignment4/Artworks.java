package com.example.assignment4;

public class Artworks {

    private String title;
    private int year;
    private double price;

    public Artworks(String title, int year, double price) {
        this.title = title;
        this.year = year;
        this.price = price;
    }

    public String getTitle() { return title; }
    public int getYear() { return year; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return "Artwork → Title: " + title + ", Year: " + year + ", Price: $" + price;
    }
}