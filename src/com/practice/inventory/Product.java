package com.practice.inventory;

public class Product {
    private int productId;
    private String productName;
    private Double price;
    private int quantity;

    public int getProductId(){
        return productId;
    }
    public String getProductName(){
        return productName;
    }
    public Double getPrice(){
        return price;
    }
    public int getQuantity(){
        return quantity;
    }

    public void setPrice(Double price){
        this.price = price;
    }
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

    public Product(int productId, String productName, Double price, int quantity){
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }
}
