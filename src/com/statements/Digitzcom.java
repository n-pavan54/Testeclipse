package com.statements;

import java.util.Scanner;

public class Digitzcom {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int lastdigit=n%10;
		int firstdigit=n/100;
		
		if(lastdigit==firstdigit) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
	}

}
