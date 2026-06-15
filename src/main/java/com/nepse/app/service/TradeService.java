package com.nepse.app.service;

import com.nepse.app.config.DatabaseConfig;
import com.nepse.app.model.Trade;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TradeService {

    public void save(Trade t) {

        String sql = "INSERT INTO trades(symbol,buyer,seller,quantity,rate) VALUES (?,?,?,?,?)";

        try (Connection conn = DatabaseConfig.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

ps.setString(1, t.getSymbol());
ps.setString(2, t.getBuyer());
ps.setString(3, t.getSeller());
ps.setInt(4, t.getQuantity());
ps.setDouble(5, t.getRate());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}