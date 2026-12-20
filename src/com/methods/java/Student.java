package com.methods.java;

public class Student {
	int marks = 100;
	String name = "Pavan";
	int age = 22;

	static void display(Student s) {
		System.out.println("Marks of Student: " + s.marks);
		System.out.println("Marks of Student: " + s.name);
		System.out.println("Marks of Student: " + s.age);

	}



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student ob = new Student();
		display(ob);

	}
}
