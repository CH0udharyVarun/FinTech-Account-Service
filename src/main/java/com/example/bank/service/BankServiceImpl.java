package com.example.bank.service;

import com.example.bank.model.Account;
import com.example.bank.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BankServiceImpl implements BankService {

    @Autowired
    private AccountRepository repository;

    @Override
    public Account createAccount(Account account) {
        account.setBalance(0.0); // start with 0
        return repository.save(account);
    }

    @Override
    public Account deposit(String accountNumber, double amount) {
        Account acc = getAccountByNumber(accountNumber);
        acc.setBalance(acc.getBalance() + amount);
        return repository.save(acc);
    }

    @Override
    public Account withdraw(String accountNumber, double amount) {
        Account acc = getAccountByNumber(accountNumber);
        if (acc.getBalance() < amount) throw new RuntimeException("Insufficient funds");
        acc.setBalance(acc.getBalance() - amount);
        return repository.save(acc);
    }

    @Override
    public void transfer(String fromAcc, String toAcc, double amount) {
        withdraw(fromAcc, amount);
        deposit(toAcc, amount);
    }

    @Override
    public Account getAccountByNumber(String accountNumber) {
        return repository.findByAccountNumber(accountNumber)
                         .orElseThrow(() -> new RuntimeException("Account not found"));
    }
}
