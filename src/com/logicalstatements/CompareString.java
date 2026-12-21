package com.logicalstatements;

import java.util.Scanner;

public class CompareString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter your String: ");
		String s=sc.next();
		String input="Java123";
		if(s.equals(input)) {
			System.out.println("Access Granted!!");
		}else {
			System.out.println("Not!!");
		}
	}

}
