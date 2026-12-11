package com.constructors;

public class Car {
	String brand;
	String model;
	int year;
	Car(String brand,String model){
		this("Hero","splendor",2000);
		
	}
	Car(String brand,String model,int year){
		this.brand=brand;
		this.model=model;
		this.year=year;
	}
	void display() {
		System.out.println("Brand of the car is:"+brand);
		System.out.println("Model of the car is:"+model);
		System.out.println("Year of the car is:"+year);
	}

	public static void main(String[] args) {
		Car c=new Car("","");
		c.display();

	}

}
