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

    public static void showMenu() {
        System.out.println(
                "• 1 - Balansa bax\n" +
                        "• 2 - Pul çıxar\n" +
                        "• 3 - Pul yatır \n" +
                        "• 4 - Çıxış \n");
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
}
