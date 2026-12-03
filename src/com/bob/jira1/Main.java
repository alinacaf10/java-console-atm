package com.bob.jira1;

import java.util.Scanner;

public class Main {

    private static boolean checkPin(Scanner sc, int pin) {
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

    private static void showMenu() {
        System.out.println(
                "• 1 - Balansa bax\n" +
                        "• 2 - Pul çıxar\n" +
                        "• 3 - Pul yatır \n" +
                        "• 4 - Çıxış \n");
    }

    private static int withdraw(int minus, int balance) {

        if (minus <= 0)
            System.out.println("Menfi ve ya 0 daxil etmeyin!");
        else if (balance < minus)
            System.out.println("Dogru reqem daxil edin!");
        else {
            balance -= minus;
        }
        return balance;
    }

    private static int addToCard(int plus, int balance) {
        if (plus <= 0)
            System.out.println("Menfi ve ya 0 daxil etmeyin!");
        else {
            balance += plus;
        }
        return balance;
    }

    public static void main(String[] args) {
        int balance = 1000;
        int operation = 1;
        Scanner sc = new Scanner(System.in);
        if (checkPin(sc, 1234)) {

            while (operation != 4) {
                showMenu();
                operation = sc.nextInt();
                switch (operation) {
                    case 1:
                        System.out.println("Balans:" + balance);
                        break;
                    case 2:
                        System.out.println("Mexaric Meblegi daxil edin");
                        balance = withdraw(sc.nextInt(), balance);
                        break;
                    case 3:
                        System.out.println("Medaxil Meblegi daxil edin");
                        balance = addToCard(sc.nextInt(), balance);
                        break;
                    case 4:
                        System.out.println("Tesekkurler");
                        break;
                    default:
                        System.out.println("Duzgun emeliyyati secin");

                }
            }
        }
        sc.close();
    }
}