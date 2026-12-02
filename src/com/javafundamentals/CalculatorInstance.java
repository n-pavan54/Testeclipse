package com.javafundamentals;

public class CalculatorInstance {

	int b;

	int add(int a, int b) {
		return a + b;
	}

	int subract(int a, int b) {
		return a - b;
	}

	int multiply(int a, int b) {
		return a * b;
	}

	int divide(int a, int b) {
		if (b == 0) {
			throw new ArithmeticException("cant divide by 0");
		}
		return a / b;

	}

	int modulus(int a, int b) {
		return a % b;
	}

	public static void main(String[] args) {
		CalculatorInstance c = new CalculatorInstance();
//		c.add(100,20);
//		c.subract(100,50);
//		c.multiply(10,10);
//		c.divide(1000,10);
//		
		try {
			System.out.println("Addition=" + c.add(50, 50));
			System.out.println("Subraction=" + c.subract(150, 50));
			System.out.println("Multiplication=" + c.multiply(10, 10));
			System.out.println("Division=" + c.divide(1000, 10));
			System.out.println("Modulus=" + c.modulus(1000, 10));

		} catch (ArithmeticException e) {
			System.out.println("Cannot divide by the zero....");

		}

	}

}
