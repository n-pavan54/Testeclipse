package com.constructors;

public class constructorOne {
	int EmployeeId;
	String EmployeeName;
	double Salary;
	String CompanyName;
	String Location;
	
	

	constructorOne(int EmployeeId,String EmployeeName, double Salary, String CompanyName,String Location) {
		this.EmployeeId=EmployeeId;
		this.EmployeeName = EmployeeName;
		this.Salary = Salary;
		this.CompanyName = CompanyName;
		this.Location=Location;
	}
	constructorOne(int EmployeeId,String EmployeeName, double Salary, String CompanyName) {
		this.EmployeeId=EmployeeId;
		this.EmployeeName = EmployeeName;
		this.Salary = Salary;
		this.CompanyName = CompanyName;
	}
	constructorOne(int EmployeeId,String EmployeeName, double Salary) {
		this.EmployeeId=EmployeeId;
		this.EmployeeName = EmployeeName;
		this.Salary = Salary;
	}
	constructorOne(int EmployeeId,String EmployeeName) {
		this.EmployeeId=EmployeeId;
		this.EmployeeName = EmployeeName;

	}
	constructorOne(int EmployeeId) {
		this.EmployeeId=EmployeeId;
		
	}
	constructorOne(){
		
		System.out.println("No arg costructor");
	}


	void display() {
		System.out.println("Employee Id is:" + EmployeeId);
		System.out.println("Employee Name is:" + EmployeeName);
		System.out.println("Employee Name is:" + Salary);
		System.out.println("Employee Name is:" + CompanyName);
		System.out.println("Employee Location is:" + Location);
		System.out.println("-----------------------------------------------------------");
		
	}

	public static void main(String[] args) {
		constructorOne one = new constructorOne(1,"Pavan", 400000.00, "Deloitte","Hyd");
		constructorOne two = new constructorOne(2,"Ramesh", 300000.00, "Infosys","Vnprm");
		constructorOne three = new constructorOne(3,"Karan", 200000.00, "Unknow","Bornda");
		one.display();
		two.display();
		three.display();

	}

}

