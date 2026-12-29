package com.loops;

import java.util.Scanner;

public class PerfectNum {
	static void perfect(int n) {
		int sum = 0;
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				sum += i;
			}
		}
		if (sum == n) {
			System.out.println("perfect");
		} else {
			System.out.println("Not perfect");
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		perfect(n);
	}

}
