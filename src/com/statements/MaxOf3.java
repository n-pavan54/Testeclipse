package com.statements;

import java.util.Scanner;

public class MaxOf3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		int max;
		if (a > b) {
			max = a;
		} else {
			max = b;
		}
		if (max > c) {
			System.out.println(max + " is greater");
		} else {
			System.out.println(c + " is greater");
		}
	}

}
