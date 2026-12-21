package com.statements;

import java.util.Scanner;

public class MinOf3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		int min;
		if (a < b) {
			min = a;
		} else {
			min = b;
		}
		if (min < c) {
			System.out.println(min + " is lesser");
		} else {
			System.out.println(c + " is lesser");
		}

	}

}
