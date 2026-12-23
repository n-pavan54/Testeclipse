package com.statements;

import java.util.Scanner;

public class CurrentBillUnits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter units consumed:");
		int units = sc.nextInt();
		double totalBill = 0;
	
		
		
		if (units > 0 && units <= 50) {
			totalBill = units * 0.5;
		}else {
			if(units>50&&units<=150) {
				units=units-50;
				totalBill=50*0.5+units*0.75;
			}else {
				if(units>150&&units<=250) {
					units=units-150;
					totalBill=50*0.5+100*0.75+units*1.20;
				}else {
					units=units-250;
					totalBill=50*0.5+100*0.75+100*1.20+units*1.50;
				}
			}
		}
		System.out.println("the total bill is :"+totalBill);
	}

}
