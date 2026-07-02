package com.mmcoe.assignment4;

public class TestQueueDs {

    public static void main(String[] args) {

        QueueClass q = new QueueClass(5);

        q.insert(5);
        q.insert(15);
        q.insert(25);

        q.showQueue();

        int item = q.delete();
        System.out.println("Removed Element : " + item);

        q.showQueue();
    }
}