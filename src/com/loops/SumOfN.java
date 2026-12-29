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

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		int sum = sumOfn(n);

		System.out.println("Sum of first n numbers: " + sum);
	}

}
