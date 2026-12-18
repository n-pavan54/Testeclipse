package com.javafundamentals;

public class Ternary3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=15,b=8,c=12;
		int ans=(a<b)?
				(a<c?a:c):
				(b<c?b:c);
		System.out.println("smaller number is:"+ans);

	}

}
