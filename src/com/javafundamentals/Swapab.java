package com.javafundamentals;

import java.util.Scanner;

public class Swapab {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a value:");
		int a = sc.nextInt();
		System.out.println("enter b value: 1");
		int b = sc.nextInt();
		System.out.println("before swapping " + a);
		System.out.println("before swapping " + b);
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("After swapping "+ a);
		System.out.println("After swapping "+b);

	}

}
