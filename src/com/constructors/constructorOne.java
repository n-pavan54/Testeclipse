package com.constructors;

public class constructorOne {
	String EmployeeName;
	double Salary;
	String CompanyName;
	
	{
		System.out.println("Helloooo EveryOne !!");
	}

	constructorOne(String EmployeeName, double Salary, String CompanyName) {
		this.EmployeeName = EmployeeName;
		this.Salary = Salary;
		this.CompanyName = CompanyName;
	}

	void display() {
		System.out.println("Employee Name is:" + EmployeeName);
		System.out.println("Employee Name is:" + Salary);
		System.out.println("Employee Name is:" + CompanyName);
		System.out.println("-----------------------------------------------------------");
		
	}

	public static void main(String[] args) {
		constructorOne one = new constructorOne("Pavan", 400000.00, "Deloitte");
		constructorOne two = new constructorOne("Ramesh", 300000.00, "Infosys");
		constructorOne three = new constructorOne("Karan", 200000.00, "Unknow");
		one.display();
		two.display();
		three.display();

	}

}

