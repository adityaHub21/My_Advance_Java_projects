package com.aditya.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aditya.entity.Product;
import com.aditya.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository pr;

	public Product addPrduct(Product product) {

		return pr.save(product);
	}

	public List<Product> addMultiplePrduct(List<Product> allProduct) {

		return pr.saveAll(allProduct);
	}

	public List<Product> showAllProducts() {

		return pr.findAll();
	}

	public Product updateProductById(Product newProduct) {

		return pr.save(newProduct);
	}

	public String deleteProductById(long id) {

		pr.deleteById(id);

		return "Product with id " + id + " is deleted successfully..";
	}

}
