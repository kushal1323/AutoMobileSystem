package com.example.autopurchase.model;

public class Vehicle {

    private int id;
    private String type;
    private String brand;
    private String model;
    private int price;
    private int quantity;

    public Vehicle(int id, String type, String brand, String model, int price, int quantity) {
        this.id = id;
        this.type = type;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters

    public int getId() { return id; }
    public String getType() { return type; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public void setQuantity(int q) { this.quantity = q; }
}
