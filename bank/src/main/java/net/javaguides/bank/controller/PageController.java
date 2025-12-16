package net.javaguides.bank.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() { return "index"; }

    @GetMapping("/create")
    public String create() { return "create"; }

    @GetMapping("/account")
    public String account() { return "account"; }

    @GetMapping("/accounts")
    public String accounts() { return "accounts"; }

    @GetMapping("/deposit")
    public String deposit() { return "deposit"; }

    @GetMapping("/withdraw")
    public String withdraw() { return "withdraw"; }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }
}