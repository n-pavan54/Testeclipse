package com.methods.java;

public class FactMethod8 {

	int factorial(int number) {
		int fact=1;
		for(int i=1;i<=number;i++) {
			fact*=i;
		}
		return fact;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FactMethod8 f=new FactMethod8();
		int factorial=f.factorial(5);
		System.out.println(factorial);

	}

}
