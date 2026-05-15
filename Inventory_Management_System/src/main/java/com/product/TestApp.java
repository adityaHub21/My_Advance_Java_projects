package com.product;

import java.util.Arrays;
import java.util.List;

import com.product.controller.ProductController;
import com.product.entity.Product;

public class TestApp {

	public static void main(String[] args) {

		ProductController pc = new ProductController();

		// Electronics

		Product p1 = new Product("HpLaptop", "Electronics", 65000.00, "2025-01-10", "2028-01-10", 24, 10);
		Product p2 = new Product("SamsungPhone", "Electronics", 32000.00, "2025-03-15", "2027-03-15", 12, 20);
		Product p3 = new Product("LEDTV", "Electronics", 42000.00, "2025-05-01", "2028-05-01", 24, 6);
		Product p4 = new Product("Headphones", "Electronics", 2500.00, "2025-04-05", "2027-04-05", 12, 35);
		Product p5 = new Product("DellMonitor", "Electronics", 18000.00, "2025-02-20", "2028-02-20", 24, 14);
		Product p6 = new Product("BluetoothSpeaker", "Electronics", 3200.00, "2025-03-08", "2027-03-08", 12, 40);

		// Home / Kitchen Appliances
		Product p7 = new Product("WashingMachine", "HomeAppliance", 28000.00, "2024-12-20", "2029-12-20", 24, 8);
		Product p8 = new Product("Refrigerator", "HomeAppliance", 36000.00, "2025-01-18", "2030-01-18", 36, 5);
		Product p9 = new Product("AirConditioner", "HomeAppliance", 42000.00, "2025-04-01", "2030-04-01", 36, 6);
		Product p10 = new Product("MicrowaveOven", "KitchenAppliance", 12000.00, "2025-06-10", "2028-06-10", 24, 7);
		Product p11 = new Product("CoffeeMaker", "KitchenAppliance", 4500.00, "2025-04-10", "2028-04-10", 18, 12);
		Product p12 = new Product("InductionStove", "KitchenAppliance", 3800.00, "2025-05-12", "2028-05-12", 18, 18);

		// Dairy & Bakery
		Product p13 = new Product("Milk", "Dairy", 45.50, "2026-01-25", "2026-02-05", 0, 50);
		Product p14 = new Product("Cheese", "Dairy", 120.00, "2026-01-28", "2026-02-15", 0, 40);
		Product p15 = new Product("Butter", "Dairy", 95.00, "2026-01-26", "2026-02-20", 0, 60);
		Product p16 = new Product("Curd", "Dairy", 55.00, "2026-02-01", "2026-02-10", 0, 45);
		Product p17 = new Product("YogurtCup", "Dairy", 30.00, "2026-02-02", "2026-02-12", 0, 70);
		Product p18 = new Product("Bread", "Bakery", 35.00, "2026-01-30", "2026-02-02", 0, 100);
		Product p19 = new Product("Bun", "Bakery", 20.00, "2026-02-03", "2026-02-05", 0, 120);

		// Grocery
		Product p20 = new Product("RiceBag", "Grocery", 1250.00, "2025-12-01", "2026-12-01", 0, 25);
		Product p21 = new Product("CookingOil", "Grocery", 185.00, "2025-11-15", "2026-11-15", 0, 30);
		Product p22 = new Product("Sugar", "Grocery", 52.00, "2025-10-01", "2026-10-01", 0, 45);
		Product p23 = new Product("WheatFlour", "Grocery", 410.00, "2025-09-01", "2026-09-01", 0, 35);
		Product p24 = new Product("TeaPowder", "Grocery", 260.00, "2025-08-15", "2026-08-15", 0, 28);

		// Product newProduct = new Product("MITV", "Electronics", 24000.00,
		// "2025-05-01", "2028-05-01", 24, 6);

		List<Product> allProducts = Arrays.asList(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16,
				p17, p18, p19, p20, p21, p22, p23, p24);

		// pc.addProduct(p24);
		// pc.addAllProduct(allProducts);

		// pc.updateProductById( 3 , newProduct);

		// pc.deleteProductById(25);

		// Product p = pc.getProductById(5);
		// System.out.println(p);
		// pc.getProductById(5);

		// pc.getAllProducts();

		// pc.getProductsByCategory("Grocery");
		
		// pc.getProductsByName("Milk");
		
		// pc.getProductsPriceGreaterThan(50000);
		// pc.getProductsPriceLessThan(0);
		
		// pc.getProductsBetweenPrice(15000 , 60000);
		
		// pc.getProductsOrderByPriceAsc();
		  pc.getProductsWithWarrantyGreaterThan(6);
		
		
		
		
	}

}
