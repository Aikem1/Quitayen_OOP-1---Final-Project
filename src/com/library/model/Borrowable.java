package com.library.model;

public interface Borrowable {
    void borrow(String Name);
    void returnItem();
    boolean isBorrowed();
    String getName();
}
