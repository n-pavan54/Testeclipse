package com.javafundamentals;

public class NoArgConstructor {
	int age;
	String name;
	int rollno;
	String branch;
	int batch;

	NoArgConstructor() {
		age = 22;
		name = "Nerella Pavan";
		rollno = 12423;
		branch = "Information Tech";
		batch = 81;

	}

	void display() {
		System.out.println(age + "\n"+ name +"\n" + rollno + " \n" + branch + " \n" + batch);
	}

	public static void main(String[] args) {
		NoArgConstructor no = new NoArgConstructor();
		no.display();

	}

}
