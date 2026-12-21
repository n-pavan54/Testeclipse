package com.statements;

import java.util.Scanner;

public class PassorFail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int temp=sc.nextInt();
		if(temp>=35) {
			System.out.println("Pass");
		}else {
			System.out.println("Fail");
		}

	}

}
