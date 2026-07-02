package com.mmcoe.assignment3;

public final class StockSingleton {

    private static Stock stockObj;

    private StockSingleton() {

    }

    public static Stock getInstance() {
        if (stockObj == null) {
            stockObj = new Stock();
        }

        return stockObj;
    }
}