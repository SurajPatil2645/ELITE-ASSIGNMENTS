package com.mmcoe.assignment2;

public class TestLibrary {

    public static void main(String[] args) {

        Book b1 = new Book("Chhava");
        Book b2 = new Book("Mrutunjay");

        Member m1 = new Member("Suraj");
        Member m2 = new Member("Rohit");

        System.out.println("Initial Details: ");
        b1.displayBookInfo();
        b2.displayBookInfo();
        System.out.println();
        m1.displayMemberInfo();
        m2.displayMemberInfo();

        System.out.println("\nBook Issue Process: ");
        m1.takeBook(b1);

        System.out.println("\nUpdated Details: ");
        b1.displayBookInfo();
        b2.displayBookInfo();
        System.out.println();
        m1.displayMemberInfo();
        m2.displayMemberInfo();

        System.out.println("\nReturning Book: ");
        m1.giveBackBook();

        System.out.println("\nFinal Details: ");
        b1.displayBookInfo();
        b2.displayBookInfo();
        System.out.println();
        m1.displayMemberInfo();
        m2.displayMemberInfo();
    }
}