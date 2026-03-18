package com.myproject;

import java.util.HashMap;
import java.util.Map;

public class StockAlertView implements StockViewer {
    private double alertThresholdHigh;
    private double alertThresholdLow;
    private Map<String, Double> lastAlertedPrices = new HashMap<>();

    public StockAlertView(double highThreshold, double lowThreshold) {
        this.alertThresholdHigh = highThreshold;
        this.alertThresholdLow = lowThreshold;
    }

    @Override
    public void onUpdate(StockPrice stockPrice) {
            // TODO: Implement alert logic based on threshold conditions
        String stockCode = stockPrice.getCode();
        double currentPrice = stockPrice.getAvgPrice();
        Double lastAlertedPrice = lastAlertedPrices.get(stockCode);
        
        boolean priceChanged = lastAlertedPrice == null || !lastAlertedPrice.equals(currentPrice);
        
        if (currentPrice >= alertThresholdHigh && priceChanged) {
            alertAbove(stockCode, currentPrice);
            lastAlertedPrices.put(stockCode, currentPrice);
        }
 
        if (currentPrice <= alertThresholdLow && priceChanged) {
            alertBelow(stockCode, currentPrice);
            lastAlertedPrices.put(stockCode, currentPrice);
        }
        
        if (priceChanged && currentPrice > alertThresholdLow && currentPrice < alertThresholdHigh) {
            lastAlertedPrices.put(stockCode, currentPrice);
        }
    }

    private void alertAbove(String stockCode, double price) {
        Logger.logAlert(stockCode, price);
    }

    private void alertBelow(String stockCode, double price) {
        Logger.logAlert(stockCode, price);
    }
}
