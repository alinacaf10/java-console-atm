package com.bob.jira1.service;

import java.util.Scanner;

public class AtmService {
    public static boolean checkPin(Scanner sc, int pin) {
        System.out.println("Xosh geldiniz PIN daxil edin!");
        int count = 3;
        while (pin != sc.nextInt()) {
            count--;
            if (count == 0) {
                System.out.println("Kartiniz bloklandi");
                return false;
            } else
                System.out.println("Pin sehvdir, Qalan cehd sayi:" + count);
        }
        System.out.println("Dogrudur\n" +
                "Emeliyyati secin\n");
        return true;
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
}
