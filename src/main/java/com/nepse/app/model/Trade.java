package com.nepse.app.model;

public class Trade {

    private String contract;
    private String symbol;
    private String buyer;
    private String seller;
    private int quantity;
    private double rate;
    private double amount;

    public Trade(String contract, String symbol, String buyer, String seller,
                 int quantity, double rate, double amount) {
        this.contract = contract;
        this.symbol = symbol;
        this.buyer = buyer;
        this.seller = seller;
        this.quantity = quantity;
        this.rate = rate;
        this.amount = amount;
    }

    public String getContract() { return contract; }
    public String getSymbol() { return symbol; }
    public String getBuyer() { return buyer; }
    public String getSeller() { return seller; }
    public int getQuantity() { return quantity; }
    public double getRate() { return rate; }
    public double getAmount() { return amount; }

    @Override
    public String toString() {
        return symbol + " | Buyer: " + buyer +
                " | Seller: " + seller +
                " | Qty: " + quantity +
                " | Rate: " + rate;
    }
}
