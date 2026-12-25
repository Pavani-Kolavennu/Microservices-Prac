package com.example.demo;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InventoryController {

    @Value("${server.port}")
    private String port;

    @GetMapping("/inventory")
    public String getInventory() {
        return "Inventory Service is running on port: " + port;
    }
}
