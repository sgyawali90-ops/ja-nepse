package com.nepse.app;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.*;

public class MerolaganiScraper {

    private static final String BASE_URL =
            "https://merolagani.com/Floorsheet.aspx";

    private final HttpClient client = HttpClient.newHttpClient();

    public List<Map<String, String>> fetchPage(int page) {

        List<Map<String, String>> data = new ArrayList<>();

        try {
            String url = BASE_URL + "?page=" + page;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("User-Agent", "Mozilla/5.0")
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            Document doc = Jsoup.parse(response.body());
            Elements rows = doc.select("table tbody tr");

            for (Element row : rows) {

                Elements cols = row.select("td");

                if (cols.size() < 8) continue;

                Map<String, String> record = new HashMap<>();

                record.put("Contract", cols.get(1).text());
                record.put("Symbol", cols.get(2).text());
                record.put("Buyer", cols.get(3).text());
                record.put("Seller", cols.get(4).text());
                record.put("Quantity", cols.get(5).text());
                record.put("Rate", cols.get(6).text());
                record.put("Amount", cols.get(7).text());

                data.add(record);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return data;
    }

    public static void main(String[] args) {

        MerolaganiScraper scraper = new MerolaganiScraper();

        List<Map<String, String>> data = scraper.fetchPage(1);

        System.out.println("Rows: " + data.size());

        for (int i = 0; i < Math.min(5, data.size()); i++) {
            System.out.println(data.get(i));
        }
    }
}