package com.loops;

import java.util.Scanner;

public class SumOfN {

	static int sumOfn(int n) {
		int sum = 0;
		for (int i = 1; i <= n; i++) {
			sum += i;
		}
		return sum;
	}

	static int sumWith1(int n) {

		return n * (n + 1) / 2;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		int sum = sumOfn(n);

		int sumWithformula = sumWith1(n);
		System.out.println("sum with formula: " + sumWithformula);

		System.out.println("Sum of first n numbers: " + sum);
	}

}
