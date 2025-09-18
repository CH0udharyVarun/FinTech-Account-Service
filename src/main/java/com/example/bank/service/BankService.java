package com.example.bank.service;

import com.example.bank.model.Account;

public interface BankService {
    Account createAccount(Account account);
    Account deposit(String accountNumber, double amount);
    Account withdraw(String accountNumber, double amount);
    void transfer(String fromAcc, String toAcc, double amount);
    Account getAccountByNumber(String accountNumber);
}
