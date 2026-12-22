package com.statements;

import java.util.Scanner;

public class Dec22Task {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age: ");
		int age=sc.nextInt();
		if(age>=18) {
			System.out.println("You are eligible for voting!!");
			if(age>=60) {
				System.out.println("you are qualified for senior citizenship benefits!!");
			}else {
				System.out.println("you are not qualified for senior citizenship benefits!!");
			}
		}else {
			System.out.println("Pakkakelli aaduko !!");
		}
	}

}
