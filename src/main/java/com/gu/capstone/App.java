package com.gu.capstone;

import com.gu.capstone.domain.*;
import com.gu.capstone.exceptions.DomainException;
import com.gu.capstone.exceptions.ValidationException;
import com.gu.capstone.services.BrazilInterestService;
import com.gu.capstone.services.InterestService;
import com.gu.capstone.services.SimpleInterestService;
import com.gu.capstone.services.TransactionService;
import com.gu.capstone.util.Box;
import com.gu.capstone.util.CSVUtil;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class App {
    public static void main(String[] args) {

        System.out.println("=== Java Capstone ===");

        //1 - Modelagem e POO
        Customer gu = new Customer("Gustavo Araujo", "guucarlos18@fmail.com");
        Account cc = new CheckingAccount(1001, gu, 500.0);
        Account poup = new SavingsAccount(2001, gu, 0.005);
        Account pj = new BusinessAccount(3001, gu, 12.0);

        // 2 - Operações com DomaiException (unchecked)
        try {
            cc.deposit(1000.0);
            cc.withdraw(300.0);
            poup.deposit(2000.0);
            poup.withdraw(50.0);
            pj.deposit(5000.0);
            pj.withdraw(1000.0);
        } catch (DomainException e){
            System.out.println("Erro de domínio: " + e.getMessage());
        }

        // 3 - Interface default vs sobreescrita (juros)
        InterestService composto = new BrazilInterestService(2.0);
        InterestService simples = new SimpleInterestService(2.0);
        System.out.printf("%nCompostos (2%%, 6m): %.2f%n", composto.payment(1000.0,6));
        System.out.printf("%nSimples (2%%, 6m): %.2f%n", simples.payment(1000.0,6));

        // 4 - Data/hora e Duration
        LocalDateTime t0 = LocalDateTime.now();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        cc.addTransaction(new Transaction(t0, 1000.0, TransactionType.DEPOSIT, "Depósito inicial"));
        cc.addTransaction(new Transaction(t0.plusMinutes(3),-300.0,TransactionType.WITHDRAW,"Saque realizado"));
        System.out.println("\nAgora: " + fmt.format(t0));
        System.out.println("Minutos entre operações: " + Duration.between(t0,t0.plusMinutes(3)).toMinutes());

        // 5 - Coleções e Streams
        List<Account> accounts = new ArrayList<>(List.of(cc, poup, pj));
        accounts.sort(Comparator.comparingInt(Account::getNumber));
        double totalPos = accounts.stream().mapToDouble(Account::getBalance).filter(b->b>0).sum();
        System.out.printf("%nSaldo total positivo: %.2f%n", totalPos);

        Set<String> emails = new HashSet<>(List.of(gu.getEmail(), gu.getEmail()));
        System.out.printf("Emails únicos: ", emails.size());

        Map<Integer, Account> porNumero = new HashMap<>();
        for (Account a : accounts) porNumero.put(a.getNumber(), a);
        System.out.println("Conta 1001 é: " + porNumero.get(1001).getClass().getSimpleName());

        // 6 - Transferência com checked exception
        try {
            TransactionService.transfer(cc, poup, 200.0, "Transfer. para poupança");
        } catch (ValidationException e) {
            System.out.println("Falha na transferência: " + e.getMessage());
        }

        // 7 - CSV: exportar e importar
        String csvPath = "transactions.csv"; // no diretório do projeto
        try {
            CSVUtil.exportTransactions(csvPath,accounts);
            System.out.println("\nCSV exportado: " + csvPath);

            // Limpar e reimportar só para demonstrar parsing
            for (Account a : accounts) a.getTransations().clear();
            CSVUtil.importTransactions(csvPath,porNumero);
            System.out.println("Transações reimportadas com sucesso.");
        } catch (IOException e){
            System.out.println("Erro de I/O: " + e.getMessage());
        }

        // 8 - Genéricos
        Box<String> dica = new Box<>();
        dica.setValue("Use interface com default para lógica comum.");
        System.out.println("\nBox<String>: " + dica.getValue());

        // 9 - Extratos
        for (Account a : accounts){
            System.out.println("\\n--- Extrato conta " + a.getNumber() + " (" + a.getClass().getSimpleName() + ") ---");
            a.printStatement();
        }
    }
}