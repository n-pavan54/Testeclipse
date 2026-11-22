package com.pavan.java;

//1. Create a Student class with  instance fields :
//* Name
//* Roll no 
//* Batch 
//* Mobile 
//* College Name
//In class level And 2 methods one static method and another one is the instance method set the two students details in the static method and print the details in the instance method.

public class Details {
	String Name;
	int Rollno;
	int Batch;
	Long mobileno;
	String CollegeName;
	
	static void method() {
		Details s1 =new Details();
		Details s2=new Details();
		
		s1.Name="Pavan";
		s1.Rollno=23;
		s1.Batch=81;
		s1.mobileno=8897937067L;
		s1.CollegeName="St peters engineering College";
		
		s2.Name="Ravan";
		s2.Rollno=24;
		s2.Batch=82;
		s2.mobileno=9897937067L;
		s2.CollegeName="St Martins engineering College";
		
		s1.display();
		s2.display();
	}
	void display() {
		System.out.println(Name);
		
		System.out.println(Rollno);

		System.out.println(Batch);

		System.out.println(mobileno);

		System.out.println(CollegeName);
		
		System.out.println("---------------------------------------------------------");

	}
	

	public static void main(String[] args) {
		method();
		
		// TODO Auto-generated method stub

	}

}
