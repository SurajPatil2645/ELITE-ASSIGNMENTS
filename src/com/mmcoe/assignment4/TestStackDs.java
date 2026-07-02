package com.mmcoe.assignment4;

public class TestStackDs {

    public static void main(String[] args) {

        StackClass s = new StackClass(5);

        s.insert(100);
        s.insert(200);
        s.insert(300);

        s.showStack();

        int item = s.remove();
        System.out.println("Deleted Element : " + item);

        s.showStack();
    }
}