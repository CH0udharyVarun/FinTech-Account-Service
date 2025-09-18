package com.example.bank.controller;

import com.example.bank.model.Account;
import com.example.bank.service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BankController {

    @Autowired
    private BankService service;

    // Default route
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("account", new Account());
        model.addAttribute("activeTab", "create");
        return "bank";
    }

    @GetMapping("/create")
    public String showCreatePage(Model model) {
        model.addAttribute("account", new Account());
        model.addAttribute("activeTab", "create");
        return "bank";
    }

    @GetMapping("/deposit")
    public String showDepositPage(Model model) {
        model.addAttribute("account", new Account());
        model.addAttribute("activeTab", "deposit");
        return "bank";
    }

    @GetMapping("/withdraw")
    public String showWithdrawPage(Model model) {
        model.addAttribute("account", new Account());
        model.addAttribute("activeTab", "withdraw");
        return "bank";
    }

    @GetMapping("/transfer")
    public String showTransferPage(Model model) {
        model.addAttribute("account", new Account());
        model.addAttribute("activeTab", "transfer");
        return "bank";
    }

    @GetMapping("/balance")
    public String showBalancePage(Model model) {
        model.addAttribute("account", new Account());
        model.addAttribute("activeTab", "check");
        return "bank";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute Account account, Model model) {
        try {
            Account saved = service.createAccount(account);
            model.addAttribute("message", "Account created with number: " + saved.getAccountNumber());
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        model.addAttribute("account", new Account());
        model.addAttribute("activeTab", "create");
        return "bank";
    }

    @PostMapping("/deposit")
    public String deposit(@RequestParam String accountNumber, @RequestParam double amount, Model model) {
        try {
            service.deposit(accountNumber, amount);
            model.addAttribute("message", "Deposited successfully to account " + accountNumber);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        model.addAttribute("account", new Account());
        model.addAttribute("activeTab", "deposit");
        return "bank";
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam String accountNumber, @RequestParam double amount, Model model) {
        try {
            service.withdraw(accountNumber, amount);
            model.addAttribute("message", "Withdrawn successfully from account " + accountNumber);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        model.addAttribute("account", new Account());
        model.addAttribute("activeTab", "withdraw");
        return "bank";
    }

    @PostMapping("/transfer")
    public String transfer(@RequestParam String fromAccount,
                           @RequestParam String toAccount,
                           @RequestParam double amount, Model model) {
        try {
            service.transfer(fromAccount, toAccount, amount);
            model.addAttribute("message", "Transferred Rs. " + amount + " from " + fromAccount + " to " + toAccount);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        model.addAttribute("account", new Account());
        model.addAttribute("activeTab", "transfer");
        return "bank";
    }

    @PostMapping("/balance")
    public String check(@RequestParam String accountNumber, Model model) {
        try {
            Account account = service.getAccountByNumber(accountNumber);
            model.addAttribute("balance", account.getBalance());
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        model.addAttribute("account", new Account());
        model.addAttribute("activeTab", "check");
        return "bank";
    }
}
