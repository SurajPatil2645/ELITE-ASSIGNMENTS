package com.mmcoe.assignment2;

public class Book {

    private String bookName;
    private boolean available;

    public Book(String bookName) {
        this.bookName = bookName;
        this.available = true;
    }

    public String getBookName() {
        return bookName;
    }

    public boolean isAvailable() {
        return available;
    }

    public void issue() {
        available = false;
    }

    public void submit() {
        available = true;
    }

    public void displayBookInfo() {
        System.out.println("Book Name : " + bookName);
        System.out.println("Availability : " +
                (available ? "Available" : "Issued"));
    }
}