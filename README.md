# Real-time Stock Monitoring System — Advanced Programming Assignment 2

A Java application that simulates real-time stock price monitoring for **HOSE** and **HNX** exchanges, demonstrating the **Observer**, **Adapter**, and **Singleton** design patterns.

## Design Patterns Used

| Pattern | Applied in |
|---------|-----------|
| **Observer** | `StockFeeder` notifies `StockViewer` implementations on price updates |
| **Adapter** | `HoseAdapter` / `HnxAdapter` wrap exchange-specific libs into a unified `PriceFetcher` interface |
| **Singleton** | `StockFeeder` maintains a single shared instance |

## Project Structure

```
src/
├── main/
│   ├── java/com/myproject/
│   │   ├── Main.java
│   │   ├── Stock.java / StockPrice.java
│   │   ├── StockFeeder.java          # Singleton + Observer subject
│   │   ├── StockViewer.java          # Observer interface
│   │   ├── StockRealtimePriceView.java
│   │   ├── StockAlertView.java
│   │   ├── StockTickerView.java      # Logs every 10 seconds
│   │   ├── PriceFetcher.java         # Adapter interface
│   │   ├── PriceFetchManager.java    # Schedules fetching every 1 minute
│   │   ├── HoseAdapter.java / HnxAdapter.java
│   │   ├── HosePriceFetchLib.java / HnxPriceFetchLib.java
│   │   └── Logger.java
│   └── resources/
│       └── stocks.json               # Stock price data (HOSE + HNX)
└── pom.xml
```

## Build & Run

```bash
# Compile and package
mvn clean package

# Run
mvn exec:java -Dexec.mainClass=com.myproject.Main
```

Requirements: **Java 8+**, **Maven 3+**

## View Types

| Viewer | Behavior |
|--------|----------|
| `StockRealtimePriceView` | Logs price update every time a change is received |
| `StockTickerView` | Logs OHLCV summary every **10 seconds** |
| `StockAlertView` | Fires alert when price exceeds high/low thresholds |

## Stock Data

Prices are read from `stocks.json` — covers 5 HOSE stocks (VIC, VNM, HPG, MWG, VCB) and 5 HNX stocks (SHB, ACB, PVS, VCS, BVS). Each fetch picks a random data point to simulate live price movement.

## Course

**CO2039 — Advanced Programming** — Ho Chi Minh City University of Technology (HCMUT)
