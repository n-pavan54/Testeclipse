package com.statements;

import java.util.Scanner;

public class First {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if (n == 0) {
			System.out.println("Zeroo");
		} else {
			if (n > 0) {
				System.out.println("positive");
			} else {
				System.out.println("negative");
			}
		}
	}

}
