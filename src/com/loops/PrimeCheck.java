package com.loops;

import java.util.Scanner;

public class PrimeCheck {
	static void primecheck(int n) {
		int count = 0;
		if (n <= 1) {
			System.out.println("not prime");
			return;
		}
		for (int i = 2; i <= Math.sqrt(n); i++) {
			if (n % i == 0) {
				count++;
				break;
			}
		}
		if (count == 0) {
			System.out.println("prime");
		} else {
			System.out.println("not prime");
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		primecheck(n);

	}

}
