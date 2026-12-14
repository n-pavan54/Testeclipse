package com.methods.java;

public class OverloadingMethod9 {
	int add(int a, int b) {
		return a + b;

	}

	int add(int a, int b, int c) {
		return a + b + c;

	}

	double add(double a, double b) {
		return a + b;

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		OverloadingMethod9 O = new OverloadingMethod9();
		int ab = O.add(10, 20);
		int abc = O.add(10, 20, 30);
		double abb = O.add(10.5, 20.5);
		
		System.out.println(ab);
		System.out.println(abc);
		System.out.println(abb);


	}

}
