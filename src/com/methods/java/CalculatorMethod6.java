package com.methods.java;

public class CalculatorMethod6 {

	int add(int a, int b) {
		return a + b;

	}

	int subtract(int a, int b) {
		return a - b;

	}

	int multiply(int a, int b) {
		return a * b;

	}

	double divide(int a, int b) {
		return a /(double) b;

	}

	public static void main(String[] args) {
		CalculatorMethod6 c = new CalculatorMethod6();
		int addition = c.add(20, 10);
		int substraction = c.subtract(20, 10);
		int multiplication = c.multiply(20, 10);
		double division = c.divide(20, 10);
		
		System.out.println("Addition of two numbers:" + addition);
		System.out.println("substraction of two numbers:" + substraction);
		System.out.println("multiplication of two numbers:" + multiplication);
		System.out.println("division of two numbers:" + division);

	}

}
