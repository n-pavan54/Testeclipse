package com.statements;

import java.util.Scanner;

public class NorDivisible {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
//		int b=sc.nextInt();
		if(a%3!=0&&a%7!=0) {
			System.out.println("neither divisible");
		}else {
			System.out.println("divisible");
		}
		

	}

}
