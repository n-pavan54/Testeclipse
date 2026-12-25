package com.allmix;

public class Emp {
	String eName;
	int eId;
	double salary;
	static String companyName = "TCS";
	static int empcount=0;

	Emp(String s, int id, double sal) {
		this.eName = s;
		this.eId = id;
		this.salary = sal;
//		this.companyName=com;
		empcount++;
	}

	void display() {
		System.out.println(eName + " " + eId + " " + salary + " " + companyName+" "+empcount);

	}

	public static void main(String[] args) {
//		System.out.println("Total employees: " + Emp.empcount);

		Emp e1 = new Emp("Pavan", 1, 100000);

		Emp e2 = new Emp("Ravan", 2, 200000);
	
		Emp e3 = new Emp("Javan", 3, 300000);
		e1.companyName="deloitte";
		System.out.println("Total employees: " + Emp.empcount);
		e1.display();
		e2.display();
		e3.display();
		

	}

}
