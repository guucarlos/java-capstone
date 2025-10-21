package com.gu.capstone.domain;

import com.gu.capstone.exceptions.DomainException;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private int number;
    private Customer owner;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    protected Account(int number, Customer owner) {
        this.number = number;
        this.owner = owner;
        this.balance = 0.0;
    }

    public int getNumber() {
        return number;
    }

    public Customer getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount){
        if (amount <= 0) throw new DomainException("Depósito deve ser positivo");
        balance += amount;
    }

    public void withdraw(double amount){
        if (amount <= 0)throw new DomainException("o Saque deve ser positivo");
        if (balance < amount) throw new DomainException("Saldo insuficiente");
        balance -= amount;
    }

    public void addTransaction(Transaction t){
        transactions.add(t);
    }

    public List<Transaction> getTransations(){
        return transactions;
    }

    public void printStatement(){
        for (Transaction t : transactions)
            System.out.println(t);
        System.out.printf("Saldo atual: %.2f%n", balance);
    }
}
