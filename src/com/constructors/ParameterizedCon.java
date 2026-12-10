package com.constructors;

public class ParameterizedCon {
	String name;
	int age;
	String loc;
	int sal;
	long mobileno;

	ParameterizedCon(String name, int age, String loc, int sal, long mobileno) {
		System.out.println("Parameterized constructor called!!");
		this.name = name;
		this.age = age;
		this.loc = loc;
		this.sal = sal;
		this.mobileno = mobileno;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ParameterizedCon p = new ParameterizedCon("Pavan", 22, "Hyd", 1000000, 8897937067l);
		System.out.println(p.name);
		System.out.println(p.age);
		System.out.println(p.loc);
		System.out.println(p.mobileno);
		System.out.println(p.sal);

	}

}
