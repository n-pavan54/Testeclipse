package com.constructors;

class Animal {
	String dogName;
	int age;
	double weight;
	int price;
//	Animal a = new Animal();
}

class Dog extends Animal {
	Dog() {
		super.dogName = "DoberMan";
		super.age = 2;
		super.weight = 10;
		super.price = 10000;
	}
}
//	Dog d = new Dog();
//	Animal c= new Animal();
//	c.dogName="hey";
//d.dogName="hello";
	


public class SuperAndThis extends Dog {
	void display() {
		System.out.println("the name of the dog:" + dogName);
		System.out.println("the age of the dog is year of:" + age);
		System.out.println("the weight of the dog is:" + weight);
		System.out.println("the price of the dog is:" + price);
	}

	public static void main(String[] args) {
		SuperAndThis s = new SuperAndThis();
//		Dog d = new Dog();
//		d.dogName = "hello";
//		Animal a = new Animal();
//		a.dogName="hey";
		s.display();

	}

}

