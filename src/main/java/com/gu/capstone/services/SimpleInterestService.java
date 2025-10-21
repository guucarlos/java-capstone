package com.gu.capstone.services;

public class SimpleInterestService implements InterestService{
    private double interestRate;

    public SimpleInterestService(double interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    public double getInterestRate() {
        return interestRate;
    }

    @Override
    public double payment(double amount, int months){
        if (months < 1) throw new IllegalArgumentException("Os meses devem ser maiores que zero");
        return amount + amount * (getInterestRate() / 100.0) * months;
    }
}
