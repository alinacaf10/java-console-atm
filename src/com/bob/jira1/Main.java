package com.bob.jira1;

import com.bob.jira1.ui.AtmMenu;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        int balance = 1000;
        int operation = 1;
        AtmMenu.start(operation, balance);


    }
}
