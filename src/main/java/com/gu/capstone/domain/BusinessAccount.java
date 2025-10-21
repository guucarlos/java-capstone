package com.gu.capstone.domain;

import com.gu.capstone.exceptions.DomainException;

public class BusinessAccount extends Account{
    private double opFee; // Taxa fixa por operacao

    public BusinessAccount(int number, Customer owner, double opFee) {
        super(number, owner);
        if (opFee < 0) throw new DomainException("Taxa inválida");
        this.opFee = opFee;
    }

    @Override
    public void withdraw(double amount){
        if (amount <= 0) throw new DomainException("Saque deve ser positivo");
        double total = amount + opFee;
        if (getBalance() < total) throw new DomainException("Saldo insuficiente para saque + taxa");
        setBalance(getBalance() - total);
    }
}
