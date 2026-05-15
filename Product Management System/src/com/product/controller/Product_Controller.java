package com.product.controller;

import java.util.List;

import com.product.entity.Product;
import com.product.service.Product_Service;

public class Product_Controller {
	
	Product_Service ps = new Product_Service();

	public void getAllProducts() {

		List<Product> allProducts = ps.getAllProducts();

		for (Product prod : allProducts) {
			System.out.println(prod);
		}
	}

	public void getProductByName(String name) {
		
		Product productByName = ps.getProductByName(name);
		
		System.out.println(productByName);
	}
	
    public void getProductById(int id) {
		
		Product productById = ps.getProductById(id);
		
		System.out.println(productById);
	}
    
    public void getProductByCategory(String category) {
		
		List<Product> productByCategory = ps.getProductByCategory(category);
		
		for (Product p : productByCategory) {
	        System.out.println(p);
	    }
	}
    
    
    public void getByAscPrice() {
		
		List<Product> productByAscPrice = ps.getByAscPrice();
		
		//System.out.println(productByAscPrice);
		
		for (Product p : productByAscPrice) {
	        System.out.println(p);
	    }
	}

//	Arrays.aslist
	
}
