package com.allmix;

public class Employe {
	String eName;
	int eId;
	double salary;

	Employe(String s, int id, double sal) {
		this.eName = s;
		this.eId = id;
		this.salary = sal;
	}

	void display() {
		System.out.println(eName+" "+eId+" "+salary);
//		System.out.println();
//		System.out.println();

	}

	public static void main(String[] args) {
		Employe e1 = new Employe("Pavan", 1, 100000);
		e1.display();

//		System.out.println(e1.eName + " " + e1.eId + " " + e1.salary);
		Employe e2 = new Employe("Ravan", 2, 200000);
		e2.display();

//		System.out.println(e2.eName + " " + e2.eId + " " + e2.salary);
		Employe e3 = new Employe("Javan", 3, 300000);
		e3.display();

//		System.out.println(e3.eName + " " + e3.eId + " " + e3.salary);

	}

}
