package com.javafundamentals;


public class CalculatorStatic {
	 static int a=5;
	static int b=10;
	 static  {
			System.out.println("Addition of two numbers ="+Add());
			System.out.println("Subraction of two numbers ="+Subract());
			System.out.println("Multiplication of two numbers ="+Multiply());
			System.out.println("Division of two numbers ="+Divide());
			
		}
	 static int Add() {
		 
		return a+b;
	}
	static int Subract() {
		return a-b;
	}
	static int Multiply() {
		return a*b;
		
	}
	static double Divide() {
		return a/b;
		
	}

	public static void main(String[] args) {
		

	}

}
