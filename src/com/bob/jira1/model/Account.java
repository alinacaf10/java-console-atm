package com.bob.jira1.model;

public class Account {
    private String name;
    private int pin;
    private int balance;
    private String[] history;
    private int historyCount;
    private int totalAccounts=0;

    public Account() {
    }

    public String getName() {
        return name;
    }

    public Account setName(String name) {
        this.name = name;
        return this;
    }

    public int getPin() {
        return pin;
    }

    public Account setPin(int pin) {
        this.pin = pin;
        return this;
    }

    public int getBalance() {
        return balance;
    }

    public Account setBalance(int balance) {
        this.balance = balance;
        return this;
    }

    public String[] getHistory() {
        return history;
    }

    public Account setHistory(String[] history) {
        this.history = history;
        return this;
    }

    public int getHistoryCount() {
        return historyCount;
    }

    public Account setHistoryCount(int historyCount) {
        this.historyCount = historyCount;
        return this;
    }

    public int getTotalAccounts() {
        return totalAccounts;
    }

    public Account(String name, int pin, int balance) {
        this.name = name;
        this.pin = pin;
        this.balance = balance;
        this.history=new String[5];
        totalAccounts++;
    }

}
