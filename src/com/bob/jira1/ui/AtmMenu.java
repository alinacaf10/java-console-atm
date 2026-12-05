package com.bob.jira1.ui;

import java.util.Scanner;

import static com.bob.jira1.service.AtmService.*;

public class AtmMenu {
    public static void start(int operation) {
        String[] users = {"Ali", "Farhad"};
        int[] pins = {1234, 4213};
        int[] balances = {1000, 2000};

        String[] history = new String[5];
        int historyCount = 0;
        System.out.println("Xosh geldiniz PIN daxil edin!");
        Scanner sc = new Scanner(System.in);
        int user = checkPin(sc, pins);
        if (user != -1) {
            System.out.println(users[user] + " Emeliyyat secin!");

            while (operation != 6) {
                showMenu();
                operation = sc.nextInt();
                switch (operation) {
                    case 1:
                        System.out.println("Balans:" + balances[user]);
                        break;
                    case 2:
                        System.out.println("Mexaric Meblegi daxil edin");
                        int minus = sc.nextInt();
                        int oldBalance = balances[user];
                        balances[user] = withdraw(minus, balances[user]);
                        if (balances[user] < oldBalance) {
                            historyCount = addHistory(history, historyCount, "Mexaric: " + minus);
                        }
                        break;
                    case 3:
                        System.out.println("Medaxil Meblegi daxil edin");
                        int plus = sc.nextInt();
                        int oldBalance2 = balances[user];
                        balances[user] = addToCard(plus, balances[user]);
                        if (balances[user] > oldBalance2) {
                            historyCount = addHistory(history, historyCount, "Medaxil: " + plus);
                        }
                        break;
                    case 4:
                        printHistory(history, historyCount);
                        break;
                    case 5:
                        System.out.println("Kocurme edilen sexsin adini daxil edin");
                        String receiverName = sc.next();
                        int receiver = findUserIndex(users, receiverName);
                        if (receiver == -1) {
                            System.out.println("Bele user yoxdur");
                            break;
                        }
                        if (user == receiver) {
                            System.out.println("Hesabiniza kocurme ede bilmezsiniz");
                            break;
                        }
                        System.out.println("Meblegi daxil edin");
                        int amount = sc.nextInt();
                        if (transfer(balances, user, receiver, amount)) {
                            historyCount = addHistory(history, historyCount, "Mexaric(Kocurme) " + amount);
                        }
                        break;
                    case 6:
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
                        "• 5 - Kocurme \n" +
                        "• 6 - Çıxış \n");
    }
}
