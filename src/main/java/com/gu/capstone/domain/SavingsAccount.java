package com.gu.capstone.domain;

import com.gu.capstone.exceptions.DomainException;

public class SavingsAccount extends Account{

    private double monthlyRate; // ex: 0.005 = 0.5% a.m.

    public SavingsAccount(int number, Customer owner, double monthlyRate) {
        super(number, owner);
        if (monthlyRate < 0) throw new DomainException("Taxa inválida");
        this.monthlyRate = monthlyRate;
    }

    public void applyMonthlyYield(){
        setBalance(getBalance() * (1.0 + monthlyRate));
    }
}
