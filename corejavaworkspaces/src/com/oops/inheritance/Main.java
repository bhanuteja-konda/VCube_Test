package com.oops.inheritance;

class Product {
	int productID;
	String productName;
	double price;

	void displayProductDetails() {
		System.out.println("Parent product details are being displayed !!");
	}
}

class Electronics extends Product {
	String brand = "Apple";

	void calculateDiscount(double price) {
		price -= (0.01 * price);
	}

	@Override
	void displayProductDetails() {
		System.out.println("Electronics product called !!");
		System.out.println("Discount for electronics is 10 percent !!");
		System.out.println("Final price after discount : " + price);
		System.out.println("The brand of Electronics is : " + brand);
	}
}

class Clothing extends Product {
	char size = 'S';
	double finalPrice = 0;

	void calculateDiscount(double price) {
		//finalPrice -= (2.5 * price);

		finalPrice =price-(0.25*price);
	}

	@Override
	void displayProductDetails() {
		System.out.println("Clothing product called !!");
		System.out.println("Discount for Clothing is 25 percent !!");
		System.out.println("Final price after discount : " + finalPrice);
		System.out.println("The size of the Product is : " + size);
	}
}

class Furniture extends Product {
	String material = "Yerra Chendhanam";

	void calculateDiscount(double price) {
		price += (0.34 * price);
	}

	@Override
	void displayProductDetails() {
		System.out.println("Furniture product called !!");
		System.out.println("Discount for Furniture is 34 percent !!");
		System.out.println("Final price after discount : " + price);
		System.out.println("The material used for the furniture is  : " + material);
	}
}

public class Main {
	void main() {
		Clothing prod = new Clothing();
		prod.calculateDiscount(1000.00);
		prod.displayProductDetails();

	}
}
