package com.practice.banking;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args){
        Accounts account = new Accounts("A1",new BigDecimal(100));
        account.deposit(new BigDecimal(200));
        account.withdraw(new BigDecimal(50));

        System.out.println("final balance "+account.getBalance());
    }
}







