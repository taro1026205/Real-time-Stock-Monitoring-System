package com.myproject;

import java.util.*;

public class StockFeeder {
    private List<Stock> stockList = new ArrayList<>();
    private Map<String, List<StockViewer>> viewers = new HashMap<>();
    private static StockFeeder instance = null;

    // TODO: Implement Singleton pattern
    private StockFeeder() {}

    public static StockFeeder getInstance() {
        // TODO: Implement Singleton logic
        if (instance == null) {
            synchronized (StockFeeder.class) {
            if (instance == null) {
            instance = new StockFeeder();
            }
        }
    }
        return instance;
    }


    public void addStock(Stock stock) {
        // TODO: Implement adding a stock to stockList
        if (stock == null) {
            return;
        }
        for (Stock s : stockList) {
            if (s.getCode().equals(stock.getCode())) {
                return; 
            }
        }
        stockList.add(stock);
    }

    public void registerViewer(String code, StockViewer stockViewer) {
        // TODO: Implement registration logic, including checking stock existence
        boolean stockExists = false;
        for (Stock stock : stockList) {
            if (stock.getCode().equals(code)) {
                stockExists = true;
                break;
            }
        }
        
        if (!stockExists) {
            Logger.errorRegister(code);
            return;
        }
        
        if (!viewers.containsKey(code)) {
            viewers.put(code, new ArrayList<>());
        }
        
        List<StockViewer> viewerList = viewers.get(code);
        
        for (StockViewer existingViewer : viewerList) {
            if (existingViewer.getClass().equals(stockViewer.getClass())) {
                Logger.errorRegister(code);
                return;
            }
        }
        
        viewerList.add(stockViewer);
    }    

    public void unregisterViewer(String code, StockViewer stockViewer) {
        // TODO: Implement unregister logic, including error logging
        boolean stockExists = false;
        for (Stock stock : stockList) {
            if (stock.getCode().equals(code)) {
                stockExists = true;
                break;
            }
        }
        
        if (!stockExists) {
            Logger.errorUnregister(code);
            return;
        }
      
        if (!viewers.containsKey(code)) {
            return;
        }
       
        List<StockViewer> viewerList = viewers.get(code);
        viewerList.remove(stockViewer);

    }

    public void notify(StockPrice stockPrice) {
        // TODO: Implement notifying registered viewers about price updates
        if (stockPrice == null) {
            return;
        }
        
        String code = stockPrice.getCode();
        
        if (viewers.containsKey(code)) {
            List<StockViewer> viewerList = viewers.get(code);
            
            // Thông báo cho tất cả viewer đã đăng ký
            for (StockViewer viewer : viewerList) {
                viewer.onUpdate(stockPrice);
            }
        }
    }
}
