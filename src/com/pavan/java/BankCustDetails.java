package com.pavan.java;

public class BankCustDetails {
	Long Account_number; 
	String Holder_Name;
	Long Mobile_Number; 
	int Balance;
	String Branch;
	
	static BankCustDetails d1=new BankCustDetails();
	static BankCustDetails d2=new BankCustDetails();
	static BankCustDetails d3=new BankCustDetails();
	static BankCustDetails d4=new BankCustDetails();
	
	static void setDetails(){
		d1.Account_number=1234567890L;
		d1.Holder_Name="Pavan";
		d1.Mobile_Number=8897937067L;
		d1.Balance=10000;
		d1.Branch="medak";
		
		d2.Account_number=987654321L;
		d2.Holder_Name="Devaa";
		d2.Mobile_Number=8097937067L;
		d2.Balance=100000;
		d2.Branch="medchal";
		
		d3.Account_number=1234567890L;
		d3.Holder_Name="Raj";
		d3.Mobile_Number=8897937067L;
		d3.Balance=10;
		d3.Branch="mzl";
		
		d4.Account_number=1234567890L;
		d4.Holder_Name="Ram";
		d4.Mobile_Number=8897937067L;
		d4.Balance=100;
		d4.Branch="mysore";
		
		d1.printDetails();
		d2.printDetails();
		d3.printDetails();
		d4.printDetails();
		
	}
	
	void printDetails() {
		System.out.println(Account_number);
		System.out.println(Holder_Name);
		System.out.println(Mobile_Number);
		System.out.println(Balance);
		System.out.println(Branch);
		System.out.println("--------------------------------------------");
		
	}
	public static void main(String[] args) {
		setDetails();
		// TODO Auto-generated method stub

	}

}
