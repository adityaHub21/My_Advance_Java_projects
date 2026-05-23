package com.product.Services;

import java.util.List;

import com.product.entity.Product;
import com.product.repository.ProductRepository;

public class ProductService {

	ProductRepository pr = new ProductRepository();

	public Product addProduct(Product product) {

		if (product != null) {

			if (product.getName() != null && product.getPrice() > 0 && product.getQuantity() > 0) {

				pr.addProduct(product);

			} else {
				throw new RuntimeException("Invalid Data..");
			}
		} else {
			throw new RuntimeException("Something went wrong..");
		}

		return product;
	}

	public List<Product> addAllProduct(List<Product> allProducts) {

		for (Product product : allProducts) {

			if (product != null) {

				if (product.getName() != null && product.getPrice() > 0 && product.getQuantity() > 0) {

					pr.addProduct(product);

				} else {
					throw new RuntimeException("Please check Data.. Invalid Data ..");
				}
			} else {
				throw new RuntimeException("Can't add Null values ..Something went wrong..");
			}

		}

		return allProducts;
	}

	public int updateProductById(int id, Product newProduct) {

		if (id > 0 && newProduct != null) {

			return pr.updateProductById(id, newProduct);

		} else {

			throw new RuntimeException("Can't update product..");
		}

	}

	public int deleteProductById(int id) {

		if (id > 0) {

			pr.deleteProductById(id);

			System.out.println(id + "Id Product Deleted ");

		} else {
			System.out.println("Id not found...Please provide valid Id.. ");
		}

		return id;
	}

	public Product getProductById(int id) {

		if (id > 0) {

			return pr.getProductById(id);
		} else {

			throw new RuntimeException("id not found ! please provide valid id..");
		}

	}

	public List<Product> getAllProducts() {

		List<Product> products = pr.getAllProducts();

		if (products == null || products.isEmpty()) {

			throw new RuntimeException("No products found");
		}

		return products;

	}

	public List<Product> getProductsByCategory(String category) {

		List<Product> products = pr.getProductsByCategory(category);

		if (products == null || products.isEmpty()) {

			throw new RuntimeException("No products found");
		}

		return products;

	}

	public List<Product> getProductsByName(String name) {

		List<Product> products = pr.getProductsByName(name);

		if (products == null || products.isEmpty()) {

			throw new RuntimeException("No products found");
		}

		return products;

	}

	public List<Product> getProductsPriceGreaterThan(double price) {

		List<Product> products = pr.getProductsPriceGreaterThan(price);

		if (products == null || products.isEmpty()) {

			throw new RuntimeException("No products found");
		}

		return products;

	}

	public List<Product> getProductsPriceLessThan(double price) {

		List<Product> products = pr.getProductsPriceLessThan(price);

		if (products == null || products.isEmpty()) {

			throw new RuntimeException("No products found");
		}

		return products;

	}

	public List<Product> getProductsBetweenPrice(double min, double max) {

		if (min <= 0 || max <= 0) {

			throw new RuntimeException("Price must be greater than zero..");
		}

		List<Product> products = pr.getProductsBetweenPrice(min, max);

		if (products == null || products.isEmpty()) {

			throw new RuntimeException("No products found");
		}

		return products;
	}

	public List<Product> getProductsOrderByPriceAsc() {

		List<Product> products = pr.getProductsOrderByPriceAsc();

		return products;
	}

	public  List<Product> getProductsOrderByPriceDesc() {

		List<Product> products = pr.getProductsOrderByPriceDesc();

		return products;
	}
	
	public List<Product> getProductsWithWarrantyGreaterThan(int months){
		
		List<Product> products = pr.getProductsWithWarrantyGreaterThan(months);

		return products;
	}

}
