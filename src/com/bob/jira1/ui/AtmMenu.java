package com.bob.jira1.ui;

import java.util.Scanner;

import static com.bob.jira1.service.AtmService.*;

public class AtmMenu {
    public static void start(int operation,int balance){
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
    private static void showMenu() {
        System.out.println(
                "• 1 - Balansa bax\n" +
                        "• 2 - Pul çıxar\n" +
                        "• 3 - Pul yatır \n" +
                        "• 4 - Çıxış \n");
    }
}
