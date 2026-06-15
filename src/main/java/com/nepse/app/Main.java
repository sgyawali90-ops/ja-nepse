package com.nepse.app;

import com.nepse.app.model.Trade;
import com.nepse.app.scraper.FloorsheetScraper;
import com.nepse.app.analysis.BrokerAnalysisEngine;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("NEPSE ANALYZER STARTED");

        FloorsheetScraper scraper = new FloorsheetScraper();
        List<Trade> trades = scraper.fetch(2);

        System.out.println("Total Trades: " + trades.size());

        for (int i = 0; i < Math.min(10, trades.size()); i++) {
            System.out.println(trades.get(i));
        }

        BrokerAnalysisEngine engine = new BrokerAnalysisEngine();
        engine.analyze(trades);
    }
}
