package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Account;
import com.example.demo.repository.AccountRepository;

@Controller
public class LoginController {

    @Autowired
    private AccountRepository accountRepository;

    @GetMapping("/login")
    public String login() {

        return "login";
    }

    @PostMapping("/login")
    public String loginProcess(
            @RequestParam String accountEmail,
            @RequestParam String password) {

        Account account =
                accountRepository.findByAccountEmailAndPassword(
                        accountEmail,
                        password);

        if (account != null) {

            return "redirect:/blog/list";
        }

        return "redirect:/login";
    }

    @GetMapping("/register")
    public String register() {

        return "register";
    }

    @PostMapping("/register")
    public String registerProcess(
            @RequestParam String accountName,
            @RequestParam String accountEmail,
            @RequestParam String password) {

        Account account = new Account();

        account.setAccountName(accountName);
        account.setAccountEmail(accountEmail);
        account.setPassword(password);

        accountRepository.save(account);

        System.out.println("保存成功：" + accountName);

        return "redirect:/login";
    }

    @GetMapping("/logout")
    public String logout() {

        return "redirect:/login";
    }
}