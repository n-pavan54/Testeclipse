package com.statements;

import java.util.Scanner;

public class LastDigEvenOrOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		if(num%2==0) {
			System.out.println("even");
		}else {
			System.out.println("Odd");
		}

	}

}
