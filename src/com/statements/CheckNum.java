package com.statements;

import java.util.Scanner;

public class CheckNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n = sc.nextInt();
		if(n%5==0&&n%11==0) {
			System.out.println("Yes the number is divisible!");
		}else {
			System.out.println("the number not divisible!");
		}

	}

}
