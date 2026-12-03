package com.bob.jira1;

import java.util.Scanner;

import static com.bob.jira1.service.AtmService.*;

public class Main {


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