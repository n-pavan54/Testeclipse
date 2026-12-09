package com.constructors;

public class ConstructorChaining {
	int EmployeeId;
	String EmployeeName;
	double Salary;
	String CompanyName;
	String Location;

	ConstructorChaining(int EmployeeId, String EmployeeName, double Salary, String CompanyName, String Location) {
		this.EmployeeId = EmployeeId;
		this.EmployeeName = EmployeeName;
		this.Salary = Salary;
		this.CompanyName = CompanyName;
		this.Location = Location;
	}

	ConstructorChaining(int EmployeeId, String EmployeeName, double Salary, String CompanyName) {
		this(EmployeeId, EmployeeName, Salary, CompanyName,"nothing");
		System.out.println("Four arg costructor");
	}

	ConstructorChaining(int EmployeeId, String EmployeeName, double Salary) {
		this(EmployeeId, EmployeeName, Salary, "Unknown");
		System.out.println("Three arg costructor");
	}
	
	ConstructorChaining(int EmployeeId, String EmployeeName) {
		this( EmployeeId,  EmployeeName, 0.0);
		System.out.println("Two arg costructor");

	}

	ConstructorChaining(int EmployeeId) {
		this( EmployeeId, "Not recieved");
		System.out.println("One arg costructor");

	}

	ConstructorChaining() {
		this(1);
		System.out.println("No arg costructor");
	}

	void display() {
		System.out.println("Employee Id is:" + EmployeeId);
		System.out.println("Employee Name is:" + EmployeeName);
		System.out.println("Employee Salary is:" + Salary);
		System.out.println("Employee Company's Name:" + CompanyName);
		System.out.println("Employee's Location :" + Location);
		System.out.println("-----------------------------------------------------------");
		
	}

	public static void main(String[] args) {
		ConstructorChaining one = new ConstructorChaining(1, "Pavan", 400000.00, "Deloitte");
		ConstructorChaining two = new ConstructorChaining(2, "Ramesh", 300000.00);
		ConstructorChaining three = new ConstructorChaining(3, "Karan");
		one.display();
		two.display();
		three.display();
	}

}
