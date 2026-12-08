package com.bob.jira1.ui;

import com.bob.jira1.model.Account;

import java.util.Scanner;

import static com.bob.jira1.service.AtmService.*;

public class AtmMenu {
    public static void start(int operation) {
        Account[] accounts = new Account[2];
        accounts[0] = new Account("Ali", 1234, 1000);
        accounts[1] = new Account("Farhad", 1432, 2000);

        System.out.println("Xosh geldiniz PIN daxil edin!");
        Scanner sc = new Scanner(System.in);
        Account account = checkPin(sc, accounts);
        if (account != null) {
            System.out.println(account.getName() + " Emeliyyat secin!");
            while (operation != 8) {
                showMenu();
                operation = sc.nextInt();
                switch (operation) {
                    case 1:
                        System.out.println("Balans:" + account.getBalance());
                        break;
                    case 2:
                        System.out.println("Mexaric Meblegi daxil edin");
                        int minus = sc.nextInt();
                        int oldBalance = account.getBalance();
                        withdraw(minus, account);
                        if (account.getBalance() < oldBalance) {
                            addHistory(account, "Mexaric: " + minus);
                        }
                        break;
                    case 3:
                        System.out.println("Medaxil Meblegi daxil edin");
                        int plus = sc.nextInt();
                        int oldBalance2 = account.getBalance();
                        addToCard(plus, account);
                        if (account.getBalance() > oldBalance2) {
                            addHistory(account, "Medaxil: " + plus);
                        }
                        break;
                    case 4:
                        printHistory(account);
                        break;
                    case 5:
                        System.out.println("Kocurme edilen sexsin adini daxil edin");
                        String receiverName = sc.next();
                        Account receiver = findAccount(accounts, receiverName);
                        if (receiver == null) {
                            System.out.println("Bele user yoxdur");
                            break;
                        }
                        if (account == receiver) {
                            System.out.println("Hesabiniza kocurme ede bilmezsiniz");
                            break;
                        }
                        System.out.println("Meblegi daxil edin");
                        int amount = sc.nextInt();
                        if (transfer(account, receiver, amount)) {
                            addHistory(account, "Mexaric(Kocurme) " + amount);
                            addHistory(receiver, "Medaxil(Kocurme) " + amount);
                        }
                        break;
                    case 6:
                        System.out.println("Kohne sifre daxil edin");
                        int oldPass = sc.nextInt();
                        if (oldPass == account.getPin()) {
                            System.out.println("Yeni sifre daxil edin");
                            int newPass = sc.nextInt();
                            System.out.println("Yeni sifre Tesdiq edin");
                            int newPass2 = sc.nextInt();
                            if (newPass == newPass2) {
                                if (changePin(account, newPass)) {
                                    addHistory(account, "PIN deyishdi");
                                }
                            } else System.out.println("Sifre uyusmur");
                        } else System.out.println("Kohne sifre sehvdir");
                        break;

                    case 7:
                        Account newAccount = changeUser(accounts, sc);
                        if (newAccount != null) {
                            if (account != newAccount) {
                                System.out.println(newAccount.getName() + " Xosh geldiniz");
                                account = newAccount;
                            } else {
                                System.out.println("Eyni userdesiniz");
                            }
                        } else {
                            operation = 8;
                            System.out.println("Tesekkurler");

                        }
                        break;
                    case 8:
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
                        "• 6 - PIN-i deyish \n" +
                        "• 7 - User-i deyish \n" +
                        "• 8 - Çıxış \n");
    }
}
