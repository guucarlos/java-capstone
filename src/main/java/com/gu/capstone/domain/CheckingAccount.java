package com.gu.capstone.domain;

import com.gu.capstone.exceptions.DomainException;

public class CheckingAccount extends Account{
    private double overdraftLimit; //limite adicional

    public CheckingAccount(int number, Customer owner, double overdraftLimit) {
        super(number, owner);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount){
        if (amount <= 0) throw new DomainException("Saque deve ser positivo");
        double available = getBalance() + overdraftLimit;
        if (amount > available) throw new DomainException("Limite insuficiente (saldo + limite)");
        double fee = 2.0;
        setBalance(getBalance()- amount - fee);
    }
}
