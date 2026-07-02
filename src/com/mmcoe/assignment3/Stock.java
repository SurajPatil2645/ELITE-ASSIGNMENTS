package com.mmcoe.assignment3;

public class Stock implements Holder, Broker, Exchange {

    private String companyCode;
    private double stockPrice;
    private int quantity;

    public Stock() {
        companyCode = "TCS";
        stockPrice = 3500.50;
        quantity = 100;
    }

    @Override
    public void displayPrice() {
        System.out.println("Displaying Stock Price");
    }

    @Override
    public void requestPrice() {
        System.out.println("Broker requested stock details");
    }

    @Override
    public void updatePrice() {
        System.out.println("Exchange updated stock price");
    }

    @Override
    public String toString() {
        return companyCode + " : Rs." + stockPrice +
                " (" + quantity + " shares)";
    }
}