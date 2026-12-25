package com.ecommerce.product_service;

import java.util.*;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController 
{
	@GetMapping("/products")
	public List<Map<String,String>> getProduct()
	{
		List<Map<String,String>> products = new ArrayList<>();
		Map<String,String> p1 = new HashMap<>();
		p1.put("Product Id", "1");
		p1.put("Product", "Laptop");
		p1.put("Price", "70000");
		products.add(p1);
		Map<String,String> p2 = new HashMap<>();
		p2.put("Product Id", "2");
		p2.put("Product", "Washing Machine");
		p2.put("Price", "50000");
		products.add(p2);
		return products;
	}
	@PostMapping("products/addProduct")
	public Map<String,String> addProduct(@RequestBody Map<String,String> product)
	{
		Map<String,String> p = new HashMap<>();
		p.put("Product Id: ", product.get("productId"));
		p.put("Product :", product.get("productName"));
		p.put("Price : ",product.get("price"));
		return p;
	}
	@PutMapping("products/updateProduct/{id}")
	public String updateProduct(@PathVariable int id)
	{
		return "Product "+id+" updated";
	}
	@DeleteMapping("products/deleteProduct/{id}")
	public String deleteProduct(@PathVariable int id)
	{
		return "Product "+id+" deleted"; 
	}
	
}
