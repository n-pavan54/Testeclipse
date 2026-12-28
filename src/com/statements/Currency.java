package com.statements;

import java.util.Scanner;

public class Currency {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Indian rupees: ");
		double inr = sc.nextInt();
		double usd = inr / 83.50;
		double eur = inr / 90.20;
		double gbp = inr / 105.80;
		double jpy = inr / 0.55;

		System.out.println(usd + " USD");
		System.out.println(eur + " EUR");
		System.out.println(gbp + " GBP");
		System.out.println(jpy + " JPY");

	}

}
