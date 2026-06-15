package com.nepse.app.analysis;

import com.nepse.app.model.Trade;

import java.util.*;

public class BrokerAnalysisEngine {

    public void analyze(List<Trade> trades) {

        Map<String, Long> buy = new HashMap<>();
        Map<String, Long> sell = new HashMap<>();

        for (Trade t : trades) {
            buy.put(t.getBuyer(), buy.getOrDefault(t.getBuyer(), 0L) + t.getQuantity());
            sell.put(t.getSeller(), sell.getOrDefault(t.getSeller(), 0L) + t.getQuantity());
        }

        System.out.println("\nTOP BUYERS:");
        buy.entrySet().stream()
                .sorted((a,b) -> Long.compare(b.getValue(), a.getValue()))
                .limit(10)
                .forEach(e -> System.out.println(e.getKey() + " -> " + e.getValue()));

        System.out.println("\nTOP SELLERS:");
        sell.entrySet().stream()
                .sorted((a,b) -> Long.compare(b.getValue(), a.getValue()))
                .limit(10)
                .forEach(e -> System.out.println(e.getKey() + " -> " + e.getValue()));
    }
}
