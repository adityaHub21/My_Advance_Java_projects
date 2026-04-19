package com.aditya.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.entity.Product;
import com.aditya.service.ProductService;

@RestController
@RequestMapping("www.amazon.com")
public class ProductController {
	
	@Autowired
	private ProductService ps;

	@PostMapping("/save")
	public Product addPrduct(@RequestBody Product product) {

		return ps.addPrduct(product);
	}
	
	@PostMapping("/save-multiple-products")
	public List<Product> addPrduct(@RequestBody List<Product> allProduct) {

		return ps.addMultiplePrduct(allProduct);
	}
	
	@GetMapping("get-All-products")
	public List<Product> showAllProducts() {
		
		return ps.showAllProducts();
	}
	
	@PutMapping("update-Product-by-Id")
	public Product updateProductById(@RequestBody Product newProduct) {

		return ps.updateProductById(newProduct);
	}
	
	@DeleteMapping("Delete-by-id/{id}")
	public String deleteProductById(@PathVariable long id) {

		ps.deleteProductById(id);

		return "Product with id " + id + " is deleted successfully..";
	}

}
