package com.statements;

import java.util.Scanner;

public class ComNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number: ");
		int n1 = sc.nextInt();
		System.out.println("Enter second number: ");
		int n2 = sc.nextInt();
		
		if (n1 == n2) 
			System.out.println("Both are same");

		if (n1 > n2) 
			System.out.println("first number is greater that is: " + n1);
		if(n2>n1) 
			System.out.println("second number is greater that is: " + n2);

		


	}

}
