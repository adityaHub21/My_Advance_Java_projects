package com.product.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.product.entity.Product;
import com.product.repo.Product_Repository;

public class Product_Service {
	
	Product_Repository pr = new Product_Repository();

	public List<Product> getAllProducts() {

		List<Product> allProducts = pr.getAllProducts();

		return allProducts;
	}

	public Product getProductByName(String name) {

		Product probyname = new Product();

		for (Product pro : pr.getAllProducts()) {

			if (pro.getName().equalsIgnoreCase(name)) {
				probyname = pro;

			}
		}

		return probyname;

	}

	public Product getProductById(int id) {
		
		Product probyId = new Product();
		
		for (Product pro : pr.getAllProducts()) {

			if (pro.getId() == id) { 
				probyId = pro;

			}
		}
			
		return probyId;
	}

//	public Product getProductByCategory(String category) {
//		
//        Product probyCat = new Product();
//		
//		for (Product pro : pr.getAllProducts()) {
//
//			if (pro.getCategory().equalsIgnoreCase(category)) { 
//				probyCat = pro;
//
//			}
//		}
//		
//		return probyCat;
//	}
	
	public List<Product> getProductByCategory(String category) {

	    List<Product> productsByCategory = new ArrayList<>();

	    for (Product pro : pr.getAllProducts()) {
	        if (pro.getCategory().equalsIgnoreCase(category)) {
	            productsByCategory.add(pro);
	        }
	    }

	    return productsByCategory;
	}

	public List<Product> getByAscPrice() {
		
		 //List<Product> product = new ArrayList<>();
		//Product product = new Product();
		
		List<Product> products = pr.getAllProducts();
		
//		 for (Product pro : pr.getAllProducts()) {
//			 
//			 pro.getPrice().compareTo(pro.getPrice());
//			 
//			 product.add(pro) ;
//			 
//		    }
		
		Collections.sort(products);
		
		return products ;
	}

	
	
}
