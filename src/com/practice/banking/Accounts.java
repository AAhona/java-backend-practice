package com.practice.banking;

import java.math.BigDecimal;

public class Accounts {

    private String accountId;
    private BigDecimal balance;
    private AccountStatus status;

    public Accounts(String accountId, BigDecimal balance){
        if(balance==null || balance.compareTo(BigDecimal.ZERO)<0){
            throw new InsufficientBalanceException("Balance should not be less than 0");
        }

        this.accountId = accountId;
        this.balance = balance;
        this.status = AccountStatus.ACTIVE;
    }

    public BigDecimal getBalance(){
        return balance;
    }
    public String getAccountId(){
        return accountId;
    }
    public AccountStatus getStatus(){
        return status;
    }

    public void deposit(BigDecimal amount){
        validateAmount(amount);
        validateAccount();

        balance = balance.add(amount);

        System.out.println("Successfully Deposited Money to the account!!");
    }

    public void withdraw(BigDecimal amount){
        validateWithdraw(amount);

        balance = balance.subtract(amount);

        System.out.println("Successfully debited money from the account!!");
    }

    public void validateAmount(BigDecimal amount){
        if(amount == null || amount.compareTo(BigDecimal.ZERO)<0){
            throw new InsufficientBalanceException("Invalid amount!");
        }
    }

    public void validateAccount(){
        if(status!=AccountStatus.ACTIVE){
            throw new InsufficientBalanceException("Account is not active");
        }
    }

    public void validateWithdraw(BigDecimal amount){
        if(amount == null || amount.compareTo(BigDecimal.ZERO)<0){
            throw new InsufficientBalanceException("Invalid withdraw request");
        }

        if(balance.compareTo(amount)<0){
            throw new InsufficientBalanceException("Insufficient Balance!");
        }
    }

    public void deActivateAccount(){
        this.status = AccountStatus.INACTIVE;

        System.out.println("Account is Deactivated Successfully");
    }
}
