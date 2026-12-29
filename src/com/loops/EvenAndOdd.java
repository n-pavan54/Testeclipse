package com.loops;

import java.util.Scanner;

public class EvenAndOdd {

	static void even(int n) {
		System.out.print("Even nummbers are: ");
		for (int i = 0; i <= n; i++) {
			if (i % 2 == 0 && i != 0) {
				System.out.print(i + " ");
			}
		}
		System.out.println();

	}

	static void odd(int n) {
		System.out.print("Odd numbers are: ");
		for (int i = 0; i <= n; i++) {
			if (i % 2 == 1) {
				System.out.print(i + " ");
			}
		}

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		even(n);
		odd(n);

	}
}
