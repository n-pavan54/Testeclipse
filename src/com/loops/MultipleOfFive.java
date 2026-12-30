package com.loops;

import java.util.Scanner;

public class MultipleOfFive {
	static void FiveMultiple(int n) {
		for (int i = 1; i <= 10; i++) {
			System.out.println(n + " * " + i + " = " + n * i);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		FiveMultiple(n);

	}

}
