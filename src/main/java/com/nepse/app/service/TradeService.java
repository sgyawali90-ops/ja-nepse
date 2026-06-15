package com.nepse.app.service;

import com.nepse.app.model.Trade;
import com.nepse.app.scraper.FloorsheetScraper;

import java.util.List;

public class TradeService {

    private final FloorsheetScraper scraper = new FloorsheetScraper();

    public List<Trade> getTrades(int pages) {
        return scraper.fetch(pages);
    }
}