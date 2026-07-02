package com.mmcoe.assignment4;

public class QueueClass {

    private int arr[];
    private int front, rear, capacity;

    public QueueClass(int capacity) {
        this.capacity = capacity;
        arr = new int[capacity];
        front = 0;
        rear = -1;
    }

    public void insert(int value) {

        if (rear == capacity - 1) {
            System.out.println("Queue is Full");
            return;
        }

        arr[++rear] = value;
        System.out.println(value + " added to queue");
    }

    public int delete() {

        if (front > rear) {
            System.out.println("Queue is Empty");
            return -1;
        }

        return arr[front++];
    }

    public void showQueue() {

        if (front > rear) {
            System.out.println("No elements in queue");
            return;
        }

        System.out.print("Queue Contents : ");

        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }
}