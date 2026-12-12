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
            System.out.println("ID cannot be a negative number.");
        }   else {
            this.id = id;
        }
    }

    public void setTitle(String title) {
        if (title == null){
            System.out.println("Title cannot be empty.");
        }   else {
            this.title = title;
        }
    }

    public void setYear(int year) {
        int currentYear = LocalDate.now().getYear();
        if (year > currentYear) {
            System.out.println("Year must be in " + currentYear + " or before.");
        } else {
            this.year = year;
        }
    }
}
