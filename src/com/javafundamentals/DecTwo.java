package com.javafundamentals;

public class DecTwo {

	public static void main(String[] args) {
		int priceOfpencil = 7;
		int userHave = 100;
		int numofpencils = userHave / priceOfpencil;
		int remainBalance = userHave % priceOfpencil;
		System.out.println("Number of pencils are:" + numofpencils);
		System.out.println("Amount Balance is:" + remainBalance);

	}

}
