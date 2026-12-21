package com.statements;

import java.util.Scanner;

public class LoginValidation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String username="pavan";
		String password="Pavan@123";
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		String s1=sc.next();
		if(s.equals(username)&&s1.equals(password)) {
			System.out.println("Valid credentials");
		}else {
			System.out.println("Inavalid");
		}
		

	}

}
