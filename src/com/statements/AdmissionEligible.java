package com.statements;

import java.util.Scanner;

public class AdmissionEligible {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your marks: ");
		int marks = sc.nextInt();
		System.out.println("enter your attendance: ");
		int attendance = sc.nextInt();

		if (marks >= 60 && attendance >= 75) {
			System.out.println("eligible");
		} else {
			System.out.println("not eligible");
		}

	}

}
