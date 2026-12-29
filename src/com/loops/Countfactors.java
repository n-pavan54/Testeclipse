package com.loops;

import java.util.Scanner;

public class Countfactors {
	static int countfactors(int n) {
		int count = 0;
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				count++;
			}
		}
		return count;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int r = countfactors(n);
		System.out.println(r);

	}

}
