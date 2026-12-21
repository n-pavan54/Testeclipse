package com.statements;

import java.util.Scanner;

public class Middleval {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		int max=Math.max(a,Math.max(b, c));
		int min=Math.min(a,Math.min(b, c));
		int sum=a+b+c;
		int mid=sum-(max+min);
		if(mid>max&&mid<min) {
			System.out.println(mid);
		}else {
			System.out.println("not found");
		}
		

		

	}

}
