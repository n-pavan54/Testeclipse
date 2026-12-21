package com.statements;

import java.util.Scanner;

public class SecondMax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
//		int largest=a;
		int smax=a;
		if (a > b && b > c) smax = b;
		if (c > b && b > a) smax = b;
		
		if (a > c && c > b) smax = c;
		if (b > c && c > a) smax = c;
		System.out.println(smax);
	}

}
