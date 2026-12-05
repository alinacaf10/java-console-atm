package com.bob.jira1.service;


import java.util.Scanner;

public class AtmService {
    public static int checkPin(Scanner sc, int[] check) {
        int count = 3;
        while (count > 0) {
            int pin = sc.nextInt();
            for (int i = 0; i < check.length; i++) {
                if (pin == check[i]) {
                    System.out.println("Dogrudur");
                    return i;
                }
            }


            count--;
            System.out.println("Pin sehvdir, Qalan cehd sayi:" + count);
        }

        System.out.println("Kartiniz bloklandi");
        return -1;
    }

    public static int withdraw(int minus, int balance) {

        if (minus <= 0)
            System.out.println("Menfi ve ya 0 daxil etmeyin!");
        else if (balance < minus)
            System.out.println("Dogru reqem daxil edin!");
        else {
            balance -= minus;
        }
        return balance;
    }

    public static int addToCard(int plus, int balance) {
        if (plus <= 0)
            System.out.println("Menfi ve ya 0 daxil etmeyin!");
        else {
            balance += plus;
        }
        return balance;
    }

    public static int addHistory(String[] history, int count, String product) {
        if (count < history.length) {
            history[count] = product;
            count++;
        } else {
            for (int i = 0; i < history.length - 1; i++) {
                history[i] = history[i + 1];
            }
            history[history.length - 1] = product;
        }
        return count;
    }

    public static void printHistory(String[] history, int count) {
        System.out.println("Tarixce");
        for (int i = 0; i < count; i++) {
            System.out.println(history[i]);
        }
    }

    public static int findUserIndex(String[] users, String userName) {
        String cleanName = userName.trim();
        for (int i = 0; i < users.length; i++) {
            if (cleanName.equalsIgnoreCase(users[i])) {
                return i;
            }
        }
        return -1;
    }

    public static boolean transfer(int[] balances, int senderIndex, int receiverIndex, int amount) {
        if (amount <= 0) {
            System.out.println("Menfi ve ya sifir daxil ede bilmezsiniz");
            return false;
        }
        if (senderIndex == receiverIndex) {
            return false;
        }
        if (balances[senderIndex] < amount) {
            System.out.println("Kifayet qeder mebleg yoxdur");
            return false;
        }
        balances[senderIndex] -= amount;
        balances[receiverIndex] += amount;
        return true;
    }

}
