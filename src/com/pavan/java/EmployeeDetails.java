package com.pavan.java;

//how to access the instance variables in the instance method...

public class EmployeeDetails {
	String EmployeeName;
	int EmployeeID;
	String Department;
	int Salary;
	String CompanyName;
	
	static void Method() {
		EmployeeDetails emp1 =new EmployeeDetails();
		EmployeeDetails emp2 =new EmployeeDetails();
		
		emp1.EmployeeName="Nerella Pavan";
		emp1.EmployeeID=1280;
		emp1.Department="Development";
		emp1.Salary=20000;
		emp1.CompanyName="Miscrosoft";
		
		emp2.EmployeeName="Nerella DevRaj";
		emp2.EmployeeID=1290;
		emp2.Department="Testing";
		emp2.Salary=10000;
		emp2.CompanyName="Delloitte";
		
		
		emp1.Display();
		emp2.Display();
		
	}
	void Display() {
		System.out.println("EmployeeName"+":"+EmployeeName);
		System.out.println("EmployeeID"+":"+EmployeeID);
		System.out.println(Department+":"+Department);
		System.out.println(Salary+":"+Salary);
		System.out.println(CompanyName+":"+CompanyName);
		System.out.println("-------------------------------------------");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Method();


	}

}
