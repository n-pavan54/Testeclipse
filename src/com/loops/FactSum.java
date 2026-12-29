package com.loops;

import java.util.Scanner;

public class FactSum {

	static int sumfactor(int n) {
		int sum = 0;
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				sum += i;
			}
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int sum = sumfactor(n);
		System.out.println(sum);
	}

}
