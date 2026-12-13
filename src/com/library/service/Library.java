package com.library.service;

import com.library.model.Book;
import com.library.model.Borrowable;
import com.library.model.LibraryItem;
import com.library.model.Magazine;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    private final ArrayList<LibraryItem> items = new ArrayList<>();
    private int newId = 1;

    public int getNewId(){
        return newId++;
    }

    public void add(LibraryItem item){
        if (item == null ){
            throw new IllegalArgumentException("Item cannot be empty.");
        }

        items.add(item);

        if (item.getId() >= newId) {
            newId = item.getId() + 1;
        }
    }

    public boolean remove(int id){
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                items.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean update(LibraryItem newItem){
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == newItem.getId()) {
                items.set(i, newItem);
                return true;
            }
        }
        return false;
    }

    public LibraryItem getById(int id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                return items.get(i);
            }
        }
        return null;
    }

    public ArrayList<LibraryItem> getAll(){
        ArrayList<LibraryItem> copy = new ArrayList<>();
        for (int i = 0; i < items.size(); i++){
            copy.add(items.get(i));
        }
        return copy;
    }

    public ArrayList<LibraryItem> search (String keyword) {
        ArrayList<LibraryItem> result = new ArrayList<>();
        if (keyword == null || keyword.trim().isEmpty()){
            return getAll();
        }

        String lowerkey = keyword.trim().toLowerCase();

        for (int i = 0; i < items.size(); i++){
            LibraryItem item = items.get(i);
            boolean Title = item.getTitle().toLowerCase().contains(lowerkey);
            boolean Author = false;

            if (item instanceof Book) {
                Book book = (Book) item;
                Author = book.getAuthor().toLowerCase().contains(lowerkey);
            }

            if (Title || Author){
                result.add(item);
            }
        }
        return result;
    }

    public void saveToFile(File file) throws IOException{
        FileWriter writer = new FileWriter(file);
        for (int i = 0; i < items.size(); i++){
            LibraryItem item = items.get(i);
            boolean borrowed = false;
            String borrower = "";

            if (item instanceof Borrowable){
                Borrowable b = (Borrowable) item;
                borrowed = b.isBorrowed();
                borrower = b.getName();
            }

            if (item instanceof Book){
                Book book = (Book) item;
                writer.write("BOOK," + book.getId() + "," + book.getTitle() + "," + book.getYear() + ","
                        + book.getAuthor() + "," + book.getGenre() + "," + borrowed + "," + borrower + "\n");
            } else if (item instanceof Magazine) {
                Magazine mag = (Magazine) item;
                writer.write("MAGAZINE," + mag.getId() + mag.getTitle() + "," + mag.getYear() + ","
                        + mag.getNumber() + ",-," + borrowed + "," + borrower + "\n");
            }
        }
        writer.close();
    }

}