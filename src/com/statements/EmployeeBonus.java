package com.statements;

import java.util.Scanner;

public class EmployeeBonus {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int exp=sc.nextInt();
		double salary=sc.nextDouble();
		if(exp>=5&&salary<50000) {
			System.out.println("recieve bonus!!");
		}else {
			System.out.println("not recieve");
		}

	}

}
