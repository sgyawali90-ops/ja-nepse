package com.nepse.app.scraper;

import com.nepse.app.model.Trade;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.*;

public class FloorsheetScraper {

    public List<Trade> fetch(int pages) {

        List<Trade> trades = new ArrayList<>();

        try {
            for (int i = 1; i <= pages; i++) {

                String url = "https://merolagani.com/Floorsheet.aspx?page=" + i;

                System.out.println("Fetching page " + i);

                Document doc = Jsoup.connect(url)
                        .userAgent("Mozilla/5.0")
                        .timeout(10000)
                        .get();

                Elements rows = doc.select("table tbody tr");

                for (Element row : rows) {

                    Elements cols = row.select("td");

                    if (cols.size() < 8) continue;

                    Trade t = new Trade(
                            cols.get(1).text(),
                            cols.get(2).text(),
                            cols.get(3).text(),
                            cols.get(4).text(),
                            Integer.parseInt(cols.get(5).text().replace(",", "")),
                            Double.parseDouble(cols.get(6).text().replace(",", "")),
                            Double.parseDouble(cols.get(7).text().replace(",", ""))
                    );

                    trades.add(t);
                }

                Thread.sleep(500);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return trades;
    }
}
