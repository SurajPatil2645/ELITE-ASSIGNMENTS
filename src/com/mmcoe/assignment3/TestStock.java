package com.mmcoe.assignment3;

public class TestStock {

    public static void main(String[] args) {

        Holder holder = StockSingleton.getInstance();
        holder.displayPrice();

        Broker broker = StockSingleton.getInstance();
        broker.requestPrice();

        Exchange exchange = StockSingleton.getInstance();
        exchange.updatePrice();

        System.out.println(holder == broker);
        System.out.println(broker == exchange);
    }
}