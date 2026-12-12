package com.bob.jira1.service;


import com.bob.jira1.model.Account;

import java.util.Scanner;

public class AtmService {
    public Account checkPin(Scanner sc, Account[] accounts) {
        int count = 3;
        while (count > 0) {
            int pin = sc.nextInt();
            for (Account account : accounts) {
                if (pin == account.getPin()) {
                    System.out.println("Dogrudur");
                    return account;
                }
            }


            count--;
            System.out.println("Pin sehvdir, Qalan cehd sayi:" + count);
        }

        System.out.println("Kartiniz bloklandi");
        return null;
    }

    public void withdraw(int minus, Account account) {

        if (minus <= 0)
            System.out.println("Menfi ve ya 0 daxil etmeyin!");
        else if (account.getBalance() < minus)
            System.out.println("Dogru reqem daxil edin!");
        else {
            account.setBalance(account.getBalance() - minus);
        }
    }

    public void addToCard(int plus, Account account) {
        if (plus <= 0)
            System.out.println("Menfi ve ya 0 daxil etmeyin!");
        else {
            account.setBalance(account.getBalance() + plus);
        }
    }

    public void addHistory(Account account, String product) {
        String[] history = account.getHistory();
        int count = account.getHistoryCount();
        if (count < history.length) {
            history[count] = product;
            count++;
            account.setHistoryCount(count);
        } else {
            for (int i = 0; i < history.length - 1; i++) {
                history[i] = history[i + 1];
            }
            history[history.length - 1] = product;
        }
    }

    public Account findAccount(Account[] accounts, String userName) {
        String cleanName = userName.trim();
        for (Account account : accounts) {
            if (cleanName.equalsIgnoreCase(account.getName())) {
                return account;
            }
        }
        return null;
    }

    public void printHistory(Account account) {
        System.out.println("Tarixce");
        for (int i = 0; i < account.getHistory().length; i++) {
            if ((account.getHistory()[i]) != null) {
                System.out.println(account.getHistory()[i]);
            }
        }
    }

    public boolean transfer(Account sender, Account receiver, int amount) {
        if (amount <= 0) {
            System.out.println("Menfi ve ya sifir daxil ede bilmezsiniz");
            return false;
        }
        if (sender == receiver) {
            return false;
        }
        if (sender.getBalance() < amount) {
            System.out.println("Kifayet qeder mebleg yoxdur");
            return false;
        }
        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);
        return true;
    }

    public boolean changePin(Account account, int newPass) {
        if (newPass >= 1000 && newPass <= 9999) {
            if (newPass == account.getPin()) {
                System.out.println("Kohne ile yeni eyni ola bilmez");
                return false;
            } else {
                account.setPin(newPass);
                System.out.println("Sifre ugurla deyisdi");
                return true;
            }
        }
        System.out.println("Sifre 4 reqemli olmalidir");
        return false;

    }

    public Account changeUser(Account[] account,Scanner sc){
        System.out.println("Sifre daxil edin");
        return checkPin(sc,account);

    }
}
