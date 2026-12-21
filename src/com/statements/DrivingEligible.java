package com.statements;

import java.util.Scanner;

public class DrivingEligible {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int age=sc.nextInt();
		boolean isHaveLisence=sc.nextBoolean();
		if(age>=18&& isHaveLisence) {
			System.out.println("eligible for voting");
		}else{
			System.out.println("not eligible");
		}

	}

}
