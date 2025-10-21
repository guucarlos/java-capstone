package com.gu.capstone.util;

import com.gu.capstone.domain.Account;
import com.gu.capstone.domain.Transaction;
import com.gu.capstone.domain.TransactionType;

import java.io.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class CSVUtil {

    public static void exportTransactions(String path, List<Account> accounts) throws IOException{
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))){
            bw.write("account_number;moment;type;amount;description");
            bw.newLine();
            for (Account a : accounts){
                for (Transaction t : a.getTransations()){
                    bw.write(a.getNumber() + ";" +
                            t.getMoment().toString() + ";" +
                            t.getType() + ";" +
                            String.format(java.util.Locale.US, "%.2f", t.getAmount()) + ";" +
                            t.getDescription());
                    bw.newLine();
                }
            }
        }
    }

    public static void importTransactions(String path, Map<Integer, Account> byNumber) throws IOException{
        try (BufferedReader br = new BufferedReader(new FileReader(path))){
            String header = br.readLine(); // ignora cabeçalho
            String line;
            while ((line = br.readLine())!= null){
                String[] p = line.split(";", -1);
                if (p.length < 5)continue;

                int number = Integer.parseInt(p[0]);
                LocalDateTime moment = LocalDateTime.parse(p[1]);
                TransactionType type = TransactionType.valueOf(p[2]);
                double amount = Double.parseDouble(p[3]);
                String description = p[4];

                Account acc = byNumber.get(number);
                if (acc != null){
                    acc.addTransaction(new Transaction(moment, amount, type, description));
                }
            }
        }
    }
}
