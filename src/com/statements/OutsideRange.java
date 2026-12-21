package com.statements;

import java.util.Scanner;

public class OutsideRange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
//		int b = sc.nextInt();
		if (a < 50 || a > 100) {
			System.out.println("out of range");
		}else {
			System.out.println("in-range");
		}

	}

}
