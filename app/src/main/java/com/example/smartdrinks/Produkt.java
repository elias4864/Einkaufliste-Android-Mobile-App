package com.example.smartdrinks;

public class Produkt {
    private String name;
    private String details;
    private Integer price; // Dieses Feld hat oben gefehlt!
    private String store;
    private String location;
    private String ablaufdatum;

    // Konstruktorname muss exakt mit dem Klassennamen übereinstimmen
    public Produkt(String name, String details, Integer price, String store, String location, String ablaufdatum) {
        this.name = name;
        this.details = details;
        this.price = price;
        this.store = store;
        this.location = location;
        this.ablaufdatum = ablaufdatum;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public String getStore() {
        return store;
    }

    public void setStore(String store) {
        this.store = store;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getAblaufdatum() {
        return ablaufdatum;
    }

    public void setAblaufdatum(String ablaufdatum) {
        this.ablaufdatum = ablaufdatum;
    }
}