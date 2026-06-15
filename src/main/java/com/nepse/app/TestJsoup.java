package com.nepse.app;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

public class TestJsoup {

    public static void main(String[] args) throws Exception {

        Document doc = Jsoup.connect("https://merolagani.com").get();

        System.out.println("Title:");
        System.out.println(doc.title());
    }
}
