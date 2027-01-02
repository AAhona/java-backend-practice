package com.practice.inventory;

public class InvalidInventoryException extends RuntimeException{

    public InvalidInventoryException(String message){
        super(message);
    }
}
