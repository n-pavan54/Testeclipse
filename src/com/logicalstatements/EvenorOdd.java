package com.logicalstatements;

import java.util.Scanner;

public class EvenorOdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your number: ");
		int n=sc.nextInt();
		if(n%2==0) {
			System.out.println("even");
		}else {
			System.out.println("Odd");
		}
		
	}

}
