package com.banking.account_service;



import java.util.Map;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account")
public class AccountController {

    @GetMapping("/details")
    public Map<String, Object> getAccountDetails() {

        return Map.of(
                "accountNumber", "1234567890",
                "accountHolder", "Pavani",
                "balance", 50000,
                "message", "Access granted"
        );
    }
}