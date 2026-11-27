package com.javafundamentals;

public class BillingSystem {
	
	byte itemCount;
	double itemPrice;
	int discount;
	char grade;

	public static void main(String[] args) {
		BillingSystem t=new BillingSystem();
		t.itemCount=100;
		t.itemPrice=999.99;
		t.discount=10;
		t.grade='A';
		double exactDiscount=t.discount;
		double subtotal=t.itemCount*t.itemPrice;
		double finalbill=subtotal-(subtotal*exactDiscount/100);
		int  roundedBill=(int) finalbill;
		int gradCode=t.grade;
		
		System.out.println(finalbill+" \n"+roundedBill+"\n"+gradCode);
		
		
		

	}

}
