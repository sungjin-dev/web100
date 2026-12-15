package com.web;

public class Book {
    private final int id;
    private final String title;
    private final String author;
    private final String publisher;
    private final int price;
    private final String description;
    private final String date;
    private final String saved_fileName;
    private final String origin_fileName;
    
    public Book(int id, String title, String author, String publisher, int price, String description, String date,
            String saved_fileName, String origin_fileName) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.price = price;
        this.description = description;
        this.date = date;
        this.saved_fileName = saved_fileName;
        this.origin_fileName = origin_fileName;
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

    public String getDescription() {
        return description;
    }

    public String getDate() {
        return date;
    }

    public String getSaved_fileName() {
        return saved_fileName;
    }

    public String getOrigin_fileName() {
        return origin_fileName;
    }
}
