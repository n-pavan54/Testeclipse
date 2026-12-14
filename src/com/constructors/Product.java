package com.constructors;

public class Product {
	String productName;
	int productPrice;
	Product(String productName,int productPrice){
		this.productName=productName;
		this.productPrice=productPrice;
	}
	Product (Product pro) {
		this.productName=pro.productName;
		this.productPrice=pro.productPrice;
	}
	
	void display() {
		System.out.println("The name of the product is: "+productName);
		System.out.println("The price of the product is: "+productPrice);
	}
	public static void main(String[] args) {
		Product p=new Product("Sunscreen",500);
		p.display();
		
		System.out.println("*******************************************");
		
		
		Product p1=new Product(p);
		p1.display();
		
	}

}
