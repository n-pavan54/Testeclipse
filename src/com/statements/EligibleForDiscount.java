package com.statements;

import java.util.Scanner;

public class EligibleForDiscount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int amount=sc.nextInt();
		boolean isHaveMembership=sc.nextBoolean();
		if(amount>=5000||isHaveMembership) {
			System.out.println("avail discount");
		}else{
			System.out.println("not ");
		}

	}

}
