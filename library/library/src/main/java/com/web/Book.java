package com.web;

public class Book {
    private final int id;
    private final String title;
    private final String author;
    private final String publisher;
    private final int price;
    private final String description;
    private final String date;
    
    public Book(int id, String title, String author, String publisher, int price, String description, String date) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.price = price;
        this.description = description;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublisher() {
        return publisher;
    }

    public int getPrice() {
        return price;
    }

    public String getdescription() {
        return description;
    }

    public String getDate() {
        return date;
    }
}
