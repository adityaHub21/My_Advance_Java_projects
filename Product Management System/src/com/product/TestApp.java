package com.product;

import com.product.controller.Product_Controller;

public class TestApp {
	
	public static void main(String[] args) {
		
		System.out.println("***** Welocme to Product App ***********");

		Product_Controller pc = new Product_Controller();

	   //pc.getAllProducts();
//	    pc.getProductById(102);
	    pc.getProductByCategory("grocery");
//	    pc.getByAscPrice();
		
	//pc.getProductByName("rice");
		
	}

}
