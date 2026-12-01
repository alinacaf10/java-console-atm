package com.bob.jira1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int balance = 1000;
        int operation = 1;
        int pin=1234;
        int count=3;
        Scanner sc = new Scanner(System.in);
        while (pin!=sc.nextInt()){
            count--;
            if (count==0) {
                System.out.println("Kartiniz bloklandi");
                sc.close();
                return;
            }
            else
                System.out.println("Pin sehvdir, Qalan cehd sayi:"+count);

        }
        System.out.println("Dogrudur\n" +
                "Emeliyyati secin\n");

        while (operation != 4) {
            System.out.println(
                    "• 1 - Balansa bax\n" +
                            "• 2 - Pul çıxar\n" +
                            "• 3 - Pul yatır \n" +
                            "• 4 - Çıxış \n");
            operation = sc.nextInt();
            switch (operation) {
                case 1:
                    System.out.println("Balans:" + balance);
                    break;
                case 2:
                    System.out.println("Mexaric Meblegi daxil edin");
                    int minus = sc.nextInt();
                    if (minus <= 0)
                        System.out.println("Menfi ve ya 0 daxil etmeyin!");
                    else if (balance < minus)
                        System.out.println("Dogru reqem daxil edin!");
                    else
                        balance -= minus;
                    break;
                case 3:
                    System.out.println("Medaxil Meblegi daxil edin");
                    int plus = sc.nextInt();
                    if (plus <= 0)
                        System.out.println("Menfi ve ya 0 daxil etmeyin!");
                    else
                        balance += plus;
                    break;
                case 4:
                    System.out.println("Tesekkurler");
                    break;
                default:
                    System.out.println("Duzgun emeliyyati secin");

            }
        }
        sc.close();
    }
}