package com.practice.inventory;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Inventory {
    List<Product> products = new ArrayList<>();

    public void addProduct(int id, String productName, Double price, int quantity){
        boolean exists = products.stream().anyMatch(p->p.getProductId()==id);
        if(exists){
            throw new InvalidInventoryException("Product already exists");
        }

        if(price.isInfinite() || price.isNaN() || price == 0){
            throw new InvalidInventoryException("Invalid price for the product.");
        }

        if(quantity<0){
            throw new InvalidInventoryException("Invalid Quantity");
        }

        products.add(new Product(id,productName,price,quantity));

        System.out.println("Successfully added product...");
    }

    public void removeProductById(int id){

        Optional<Product> productOptional = products.stream().filter(p->p.getProductId()==id).findFirst();
        if(productOptional.isEmpty()){
            throw new InvalidInventoryException("Product doesn't exists");
        }
        products.remove(productOptional.get());

        System.out.println("product is removed successfully");
    }

    public Product findById(int id){
        Optional<Product> productOptional = products.stream().filter(p->p.getProductId()==id).findFirst();
        if(productOptional.isEmpty()){
            throw new InvalidInventoryException("Product doesn't exists");
        }

        return productOptional.get();
    }

    //Stock Management

    public void addStock(int productId, int quantity){
        Product product = findById(productId);
        if(quantity<=0){
            throw new InvalidInventoryException("Quantity Should be positive.");
        }

        int newQuantity = product.getQuantity() + quantity;

        product.setQuantity(newQuantity);

        System.out.println("Successfully updated the stock..new quantity is "+product.getQuantity());
    }

    public void sellProducts(int productId, int quantity){
        Product product = findById(productId);

        if(quantity>product.getQuantity()){
            throw new InvalidInventoryException("Sorry! Only "+product.getQuantity()+" products are available");
        }

        if(quantity<=0){
            throw new InvalidInventoryException("Quantity Should be positive.");
        }

        int newQuantity = product.getQuantity()-quantity;

        product.setQuantity(newQuantity);

        System.out.println("Successfully sold "+ quantity +" products and remaining is "+ product.getQuantity());
    }

    public void findLowStockProducts(int threshold){
        products.stream().filter(p->p.getQuantity()<=threshold)
                .map(Product::getProductName)
                .forEach(System.out::println);
    }

    public void findMostExpensiveProduct(){
        String productName = products.stream().max(Comparator.comparingDouble(Product::getPrice))
                .map(Product::getProductName)
                .orElseThrow(()->new InvalidInventoryException("No products are available"));
        System.out.println("Most expensive product is "+productName);
    }

    public void findAllOutOfStockProduct(){
        products.stream()
                .filter(p->p.getQuantity()==0)
                .map(Product::getProductName)
                .forEach(System.out::println);
    }

    public double getTotalInventoryValue(){
        return products.stream().mapToDouble(p-> p.getPrice()*p.getQuantity()).sum();
    }

    public void sortByDescendingPrice(){
        products.stream().sorted(Comparator.comparingDouble(Product::getPrice).reversed())
                .map(Product::getProductName)
                .forEach(System.out::println);
    }

    public void totalNumberOfItems(){
        long count = products.stream().mapToInt(Product::getQuantity).sum();
        System.out.println("total product is "+count);
    }



























}
