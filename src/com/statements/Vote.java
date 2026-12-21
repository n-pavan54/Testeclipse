package com.statements;

import java.util.Scanner;

public class Vote {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("enter a num: ");
		int n = sc.nextInt();
		if (n >= 18) {
			System.out.println("You are eligible for voting!!");
		} else {
			System.out.println("Sorry you are not eligible!!");
		}

	}

}
