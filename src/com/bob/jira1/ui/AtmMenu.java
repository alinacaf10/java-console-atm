package com.bob.jira1.ui;

import java.util.Scanner;

import static com.bob.jira1.service.AtmService.*;

public class AtmMenu {
    public static void start(int operation, int balance) {
        String[] history = new String[5];
        int historyCount = 0;
        Scanner sc = new Scanner(System.in);

        if (checkPin(sc, 1234)) {

            while (operation != 5) {
                showMenu();
                operation = sc.nextInt();
                switch (operation) {
                    case 1:
                        System.out.println("Balans:" + balance);
                        break;
                    case 2:
                        System.out.println("Mexaric Meblegi daxil edin");
                        int minus = sc.nextInt();
                        int oldBalance = balance;
                        balance = withdraw(minus, balance);
                        if (balance < oldBalance) {
                            historyCount = addHistory(history, historyCount, "Mexaric: " + minus);
                        }
                        break;
                    case 3:
                        System.out.println("Medaxil Meblegi daxil edin");
                        int plus = sc.nextInt();
                        int oldBalance2 = balance;
                        balance = addToCard(plus, balance);
                        if (balance > oldBalance2) {
                            historyCount = addHistory(history, historyCount, "Medaxil: " + plus);
                        }
                        break;
                    case 4:
                        printHistory(history, historyCount);
                        break;
                    case 5:
                        System.out.println("Tesekkurler");
                        break;
                    default:
                        System.out.println("Duzgun emeliyyati secin");

                }
            }
        }
        sc.close();
    }

    private static void showMenu() {
        System.out.println(
                "• 1 - Balansa bax\n" +
                        "• 2 - Pul çıxar\n" +
                        "• 3 - Pul yatır \n" +
                        "• 4 - Tarixce \n" +
                        "• 5 - Çıxış \n");
    }
}
