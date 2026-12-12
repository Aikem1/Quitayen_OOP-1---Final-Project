package com.library.model;

public class Book extends Library implements Borrowable{
    private String author;
    private String genre;
    private boolean borrowed;
    private String name;

    public Book(int id, String title, int year, String author, String genre) {
        super(id, title, year);
        this.author = author;
        this.genre = genre;
        this.borrowed = false;
        this.name = "";
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null){
            throw new IllegalArgumentException("Author cannot be empty.");
        } else {
            this.author = author;
        }
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null){
            throw new IllegalArgumentException("Genre cannot be empty.");
        } else {
            this.genre = genre;
    }
}
