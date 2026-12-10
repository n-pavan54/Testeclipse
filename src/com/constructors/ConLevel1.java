package com.constructors;

public class ConLevel1 {
	String name;
	int age;
	String location;

	ConLevel1() {
		System.out.println("No arg Contructor Called!!");
		name = "pavan";
		age = 22;
		location = "mirzapally";

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConLevel1 c = new ConLevel1();
		System.out.println(c.name);
		System.out.println(c.age);
		;
		System.out.println(c.location);

	}

}
