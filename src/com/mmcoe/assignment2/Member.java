package com.mmcoe.assignment2;

public class Member {

    private String Name;
    private Book currentBook;

    public Member(String name) {
        this.Name = name;
    }

    public void takeBook(Book b) {

        if (b.isAvailable()) {
            currentBook = b;
            b.issue();
            System.out.println(Name + " has issued \"" +
                    b.getBookName() + "\"");
        } else {
            System.out.println("Sorry! " + b.getBookName() +
                    " is not available.");
        }
    }

    public void giveBackBook() {

        if (currentBook != null) {
            System.out.println(Name + " returned \"" +
                    currentBook.getBookName() + "\"");
            currentBook.submit();
            currentBook = null;
        } else {
            System.out.println(Name +
                    " has not borrowed any book.");
        }
    }

    public void displayMemberInfo() {
        System.out.println("Member Name : " + Name);

        if (currentBook == null)
            System.out.println("Borrowed Book : None");
        else
            System.out.println("Borrowed Book : " +
                    currentBook.getBookName());
    }
}