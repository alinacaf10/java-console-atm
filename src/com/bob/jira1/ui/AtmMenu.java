package com.bob.jira1.ui;

import com.bob.jira1.model.Account;
import com.bob.jira1.service.AtmService;

import java.util.Scanner;


public class AtmMenu {
    private final AtmService service;

    public AtmMenu(AtmService service) {
        this.service = service;
    }

    public void start(int operation) {
        Account[] accounts = new Account[2];
        accounts[0] = new Account("Ali", 1234, 1000);
        accounts[1] = new Account("Farhad", 1432, 2000);

        System.out.println("Xosh geldiniz PIN daxil edin!");
        Scanner sc = new Scanner(System.in);
        Account account = service.checkPin(sc, accounts);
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
                        service.withdraw(minus, account);
                        if (account.getBalance() < oldBalance) {
                            service.addHistory(account, "Mexaric: " + minus);
                        }
                        break;
                    case 3:
                        System.out.println("Medaxil Meblegi daxil edin");
                        int plus = sc.nextInt();
                        int oldBalance2 = account.getBalance();
                        service.addToCard(plus, account);
                        if (account.getBalance() > oldBalance2) {
                            service.addHistory(account, "Medaxil: " + plus);
                        }
                        break;
                    case 4:
                        service.printHistory(account);
                        break;
                    case 5:
                        System.out.println("Kocurme edilen sexsin adini daxil edin");
                        String receiverName = sc.next();
                        Account receiver = service.findAccount(accounts, receiverName);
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
                        if (service.transfer(account, receiver, amount)) {
                            service.addHistory(account, "Mexaric(Kocurme) " + amount);
                            service.addHistory(receiver, "Medaxil(Kocurme) " + amount);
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
                                if (service.changePin(account, newPass)) {
                                    service.addHistory(account, "PIN deyishdi");
                                }
                            } else System.out.println("Sifre uyusmur");
                        } else System.out.println("Kohne sifre sehvdir");
                        break;

                    case 7:
                        Account newAccount = service.changeUser(accounts, sc);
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
                """
                        • 1 - Balansa bax
                        • 2 - Pul çıxar
                        • 3 - Pul yatır\s
                        • 4 - Tarixce\s
                        • 5 - Kocurme\s
                        • 6 - PIN-i deyish\s
                        • 7 - User-i deyish\s
                        • 8 - Çıxış\s
                        """);
    }
}
