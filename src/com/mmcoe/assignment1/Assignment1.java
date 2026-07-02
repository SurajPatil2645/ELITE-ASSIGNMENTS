package com.mmcoe.assignment1;

class Vehicle
{
    Vehicle()
    {
        System.out.println("Vehicle object created");
    }

    void displayType()
    {
        System.out.println("This is a vehicle");
    }
}

class Car extends Vehicle
{
    Car()
    {
        System.out.println("Car object created");
    }

    void startCar()
    {
        System.out.println("Car started successfully");
    }

    @Override
    void displayType()
    {
        System.out.println("This is a car");
    }
}

public class Assignment1
{
    public static void main(String[] args)
    {
        Car c = new Car();
        c.displayType();
        c.startCar();


        Vehicle v = new Car();
        v.displayType();


        Car c2 = (Car) v;
        c2.displayType();
        c2.startCar();


        Object obj = new Car();

        if(obj instanceof Car)
        {
            Car temp = (Car) obj;
            temp.displayType();
            temp.startCar();
        }
    }
}