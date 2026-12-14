package com.methods.java;

public class OverloadMethod10 {
	
	void display(int a, double b) {
		System.out.println("First method: " + a + ", " + b);
		
	}
	void display(double a, int b) {
		System.out.println("Second method: " + a + ", " + b);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		OverloadMethod10 o=new OverloadMethod10();
		o.display(10, 20.5);
		o.display(10.5, 20);

	}

}
