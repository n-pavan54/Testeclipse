package com.constructors;

public class Book {

	
//	Create a Book class with instance variables title (String) and price (double).
//	Write a parameterized constructor where the parameter names are identical to the instance variable names,
//	and write a display() method to print the book details.
	String title;
	double price;
	Book(String title,double price){
		this.title=title;
		this.price=price;
	}
	void display() {
		System.out.println("the title of the book is: "+title);

		System.out.println("the price of the book is: "+price);
	}
	public static void main(String[] args) {
		Book b=new Book("Indian Polity",1999.00);
		b.display();
		
		
	}

}
