package com.javafundamentals;

import java.util.Scanner;

public class JavaDec08 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();

		int first = add(a, b);
		int second = substract(first, b);
		int third = multiply(second, b);
		int fourth = divide(third, b);

//		System.out.println(fourth);

	}

	static int add(int a, int b) {
		int c = a + b;
		System.out.println("Addition: " + c);
		return c;
	}

	static int substract(int a, int b) {
		int c = a - b;
		System.out.println("Sustraction: " + c);
		return c;
	}

	static int multiply(int a, int b) {
		int c = a * b;
		System.out.println("Multiplication: " + c);
		return c;
	}

	static int divide(int a, int b) {
		double c = a / b;
		System.out.println("Division: " + c);
		return (int) c;
	}

}
