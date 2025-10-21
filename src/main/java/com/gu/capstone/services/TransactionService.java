package com.gu.capstone.services;

import com.gu.capstone.domain.Account;
import com.gu.capstone.domain.Transaction;
import com.gu.capstone.domain.TransactionType;
import com.gu.capstone.exceptions.ValidationException;

import java.time.LocalDateTime;

public class TransactionService {

    public static void transfer(Account from, Account to, double amount, String description) throws ValidationException{
        if (from == null || to == null) throw new ValidationException("Conta inválida");
        if (amount <=0) throw new ValidationException("Valor de transfência deve ser positivo");
        if (from == to) throw new ValidationException("Contas de origem e destino não podem ser iguais");

        from.withdraw(amount);  //pode lançar DomainException (unchecked)
        from.addTransaction(new Transaction(LocalDateTime.now(), - amount, TransactionType.TRANSFER, description));

        to.deposit(amount);
        to.addTransaction(new Transaction(LocalDateTime.now(), amount, TransactionType.TRANSFER,description));
    }
}
