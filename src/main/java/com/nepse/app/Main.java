package com.nepse.app;

import com.nepse.app.model.Trade;
import com.nepse.app.scraper.FloorsheetScraper;
import com.nepse.app.analysis.BrokerAnalysisEngine;
import com.nepse.app.service.TradeService;
import com.nepse.app.util.DatabaseInitializer;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("     NEPSE ANALYZER STARTED       ");
        System.out.println("==================================");

        // 1. Initialize database (creates table if not exists)
        DatabaseInitializer.init();

        // 2. Scrape floorsheet data
        FloorsheetScraper scraper = new FloorsheetScraper();
        List<Trade> trades = scraper.fetch(2);

        System.out.println("\nTotal Trades: " + trades.size());

        // 3. Print sample trades
        System.out.println("\n--- SAMPLE TRADES ---");
        for (int i = 0; i < Math.min(10, trades.size()); i++) {
            System.out.println(trades.get(i));
        }

        // 4. Save to database
        TradeService tradeService = new TradeService();

        for (Trade t : trades) {
            tradeService.save(t);
        }

        System.out.println("\nAll trades saved to database (nepse.db)");

        // 5. Run broker analysis
        BrokerAnalysisEngine engine = new BrokerAnalysisEngine();
        engine.analyze(trades);

        System.out.println("\nNEPSE ANALYZER FINISHED SUCCESSFULLY");
    }
}