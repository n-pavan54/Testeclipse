package com.constructors;

public class EmployeeCon {
	int employeeId;
	String employeeName;
	double salary;

	static int idCounter = 1000;

	EmployeeCon(String employeeName, double salary) {
		this.employeeId = idCounter++;
		this.employeeName = employeeName;
		this.salary = salary;
	}

	EmployeeCon(EmployeeCon e) {
		this.employeeId = idCounter++;
		this.employeeName = e.employeeName;
		this.salary = e.salary;
	}

	void display() {
		System.out.println(employeeId);
		System.out.println(employeeName);
		System.out.println(salary);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EmployeeCon e1 = new EmployeeCon("Pavan", 1500000.00);

		EmployeeCon e2 = new EmployeeCon(e1);

		EmployeeCon e3 = new EmployeeCon("Ravan", 100000.00);

		EmployeeCon e4 = new EmployeeCon(e3);

		e1.display();
		System.out.println("----------");
		e2.display();
		System.out.println("----------");
		e3.display();
		System.out.println("----------");
		e4.display();

	}

}
