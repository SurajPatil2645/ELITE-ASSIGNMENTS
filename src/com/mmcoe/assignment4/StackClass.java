package com.mmcoe.assignment4;

public class StackClass {

    private int arr[];
    private int top;
    private int capacity;

    public StackClass(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        top = -1;
    }

    public void insert(int value) {

        if (top == capacity - 1) {
            System.out.println("Stack is Full");
            return;
        }

        arr[++top] = value;
        System.out.println(value + " inserted into stack");
    }

    public int remove() {

        if (top == -1) {
            System.out.println("Stack is Empty");
            return -1;
        }

        return arr[top--];
    }

    public void showStack() {

        if (top == -1) {
            System.out.println("Stack contains no elements");
            return;
        }

        System.out.print("Stack Contents : ");

        for (int i = top; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }
}