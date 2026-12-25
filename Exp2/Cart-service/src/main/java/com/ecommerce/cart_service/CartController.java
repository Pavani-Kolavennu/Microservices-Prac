package com.ecommerce.cart_service;

import java.util.*;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CartController
{
    @GetMapping("/cart")
    public List<Map<String, String>> getCart()
    {
        List<Map<String, String>> cart = new ArrayList<>();

        Map<String, String> c1 = new HashMap<>();
        c1.put("Cart Id", "101");
        c1.put("Product Id", "1");
        c1.put("Product", "Laptop");
        c1.put("Quantity", "1");
        c1.put("Price", "70000");
        cart.add(c1);

        Map<String, String> c2 = new HashMap<>();
        c2.put("Cart Id", "102");
        c2.put("Product Id", "2");
        c2.put("Product", "Washing Machine");
        c2.put("Quantity", "2");
        c2.put("Price", "50000");
        cart.add(c2);

        return cart;
    }
                                                                 
    @PostMapping("/cart/addItem")
    public Map<String, String> addItem(@RequestBody Map<String, String> item)
    {
        Map<String, String> cartItem = new HashMap<>();

        cartItem.put("Cart Id", item.get("cartId"));
        cartItem.put("Product Id", item.get("productId"));
        cartItem.put("Product", item.get("productName"));
        cartItem.put("Quantity", item.get("quantity"));
        cartItem.put("Price", item.get("price"));

        return cartItem;
    }

    @PutMapping("/cart/updateItem/{id}")
    public String updateItem(@PathVariable int id)
    {
        return "Cart item " + id + " updated";
    }

    @DeleteMapping("/cart/deleteItem/{id}")
    public String deleteItem(@PathVariable int id)
    {
        return "Cart item " + id + " deleted";
    }
}