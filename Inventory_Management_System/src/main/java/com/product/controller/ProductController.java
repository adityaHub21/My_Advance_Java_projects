package com.product.controller;

import java.util.List;

import com.product.Services.ProductService;
import com.product.entity.Product;

public class ProductController {

	ProductService ps = new ProductService();

	public Product addProduct(Product product) {

		return ps.addProduct(product);
	}

	public List<Product> addAllProduct(List<Product> allProducts) {

		return ps.addAllProduct(allProducts);

	}

	public int updateProductById(int id, Product newProduct) {

		return ps.updateProductById(id, newProduct);
	}

	public int deleteProductById(int id) {

		return ps.deleteProductById(id);
	}

	public Product getProductById(int id) {

		// ps.getProductById(id);

		Product product = ps.getProductById(id);

		if (product != null) {
			System.out.println(product);
			return product;
		} else {
			throw new RuntimeException("Product not found");
		}
	}

	public List<Product> getAllProducts() {

		List<Product> products = ps.getAllProducts();

		for (Product product : products) {
			System.out.println(product);
		}

		return products;

	}

	public List<Product> getProductsByCategory(String category) {
		List<Product> products = ps.getProductsByCategory(category);

		for (Product product : products) {
			System.out.println(product);
		}

		return products;

	}

	public List<Product> getProductsByName(String name) {

		List<Product> products = ps.getProductsByName(name);

		for (Product product : products) {
			System.out.println(product);
		}

		return products;

	}

	public List<Product> getProductsPriceGreaterThan(double price) {

		if (price <= 0) {

			throw new RuntimeException("Entered negative value...! Enter valid price.");
		}

		List<Product> products = ps.getProductsPriceGreaterThan(price);

		for (Product product : products) {
			System.out.println(product);
		}

		return products;

	}

	public List<Product> getProductsPriceLessThan(double price) {

		List<Product> products = ps.getProductsPriceLessThan(price);

		for (Product product : products) {
			System.out.println(product);
		}

		return products;
	}

	public List<Product> getProductsBetweenPrice(double min, double max) {

		List<Product> products = ps.getProductsBetweenPrice(min, max);

		for (Product product : products) {
			System.out.println(product);
		}

		return products;
	}

	public List<Product> getProductsOrderByPriceAsc() {

		List<Product> products = ps.getProductsOrderByPriceAsc();

		for (Product product : products) {
			System.out.println(product);
		}

		return products;
	}

	public List<Product> getProductsOrderByPriceDesc() {

		List<Product> products = ps.getProductsOrderByPriceDesc();

		for (Product product : products) {
			System.out.println(product);
		}

		return products;
	}

	public List<Product> getProductsWithWarrantyGreaterThan(int months) {

		List<Product> products = ps.getProductsWithWarrantyGreaterThan(months);
		
		for (Product product : products) {
			System.out.println(product);
		}

		return products;
	}

}
