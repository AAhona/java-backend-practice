package com.practice.inventory;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        Inventory inventory = new Inventory();

        inventory.addProduct(101,"Laptop",60000D,10);
        inventory.addProduct(102,"Mouse",500D,25);
        inventory.addProduct(103,"Keyboard",1500D,15);
        inventory.addProduct(104,"Monitor",12000D,5);
        inventory.addProduct(105,"Headphones",2500D,0);

        System.out.println("--------------------");
        System.out.println(inventory.getTotalInventoryValue());
        System.out.println("--------------------");
        inventory.findLowStockProducts(6);
        System.out.println("--------------------");
        inventory.findMostExpensiveProduct();
        System.out.println("--------------------");
        inventory.findAllOutOfStockProduct();
        System.out.println("--------------------");
        inventory.sortByDescendingPrice();
        System.out.println("--------------------");
        inventory.totalNumberOfItems();
        System.out.println("--------------------");
        inventory.addStock(105,10);
        System.out.println("--------------------");
        inventory.sellProducts(102,5);
        System.out.println("--------------------");

    }
}
