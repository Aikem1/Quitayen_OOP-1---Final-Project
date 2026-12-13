package com.library.model;

import com.library.service.Library;

public class Book extends LibraryItem implements Borrowable {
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
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        } else {
            this.author = author;
        }
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Genre cannot be empty.");
        } else {
            this.genre = genre.trim();
        }
    }

    @Override

    public void borrow(String borrower){
        if (borrower == null || borrower.trim().isEmpty()){
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (borrowed){
            throw new IllegalArgumentException("Item is already taken.");
        }
        this.borrowed = true;
        this.name = borrower.trim();
    }

    @Override

    public void returnItem(){
        this.borrowed = false;
        this. name = "";
    }

    @Override

    public boolean isBorrowed(){
        return borrowed;
    }

    @Override

    public String getName(){
        return name;
    }

    @Override

    public String getDetails() {
        String info;

        if (borrowed) {
            info = "Borrowed by "+ name;
        } else {
            info = "Available";
        }

        return "Book Details\n"
                + "ID: " + getId() + "\n"
                + "Title: " + getTitle() + "\n"
                + "Author: " + author + "\n"
                + "Year: " + getYear() + "\n"
                + "Genre: " + genre + "\n"
                + "Status: " + info;
    }

    @Override

    public String toString(){
        return getTitle() + "by " + author + " (" + getTitle() + ")";
    }
}