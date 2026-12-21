package com.statements;

import java.util.Scanner;

public class NumValidation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		if(num>=100&&num<=999) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}

	}

}
