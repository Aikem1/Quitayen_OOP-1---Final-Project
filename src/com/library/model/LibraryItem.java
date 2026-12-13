package com.library.model;

import java.time.LocalDate;

public abstract class LibraryItem {
    private int id;
    private String title;
    private int year;


    public LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public void setId(int id) {
        if (id <= 0){
            throw new IllegalStateException("ID cannot be a negative number.");
        }   else {
            this.id = id;
        }
    }

    public void setTitle(String title) {
        if (title == null){
            throw new IllegalStateException("Title cannot be empty.");
        }   else {
            this.title = title;
        }
    }

    public void setYear(int year) {
        int currentYear = LocalDate.now().getYear();
        if (year > currentYear || year >= 1450) {
            throw new IllegalStateException("Year must be before or during " + currentYear + " or after 1449.");
        } else {
            this.year = year;
        }
    }

    public abstract String getDetails();

    @Override

    public String toString() {
        return "[" + id + "] " + title + " (" + year + ")";
    }
}