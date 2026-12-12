package com.library.model;

public class Magazine extends LibraryItem implements Borrowable{
    private int number;
    private boolean borrowed;
    private String name;

    public Magazine(int id, String title, int year, int number) {
        super(id, title, year);
        this.borrowed = false;
        this.name = "";
    }

    public int getNumber() {
            return number;
    }

    public void setNumber(int number) {
        if (number <= 0){
            throw new IllegalArgumentException("Issue number must be greater than 0.");
        } else {
            this.number = number;
        }
    }

    @Override

    public void borrow(String name){
        if (name == null){
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (borrowed){
            throw new IllegalStateException("This Magazine is not available.");
        }
        this.borrowed = true;
        this.name = name;
    }

    @Override

    public void returnItem(){
        this.borrowed = false;
        this.name = "";
    }
}
