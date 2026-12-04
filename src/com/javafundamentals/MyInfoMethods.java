package com.javafundamentals;

import java.util.Scanner;

public class MyInfoMethods {

	void fullName(String fname, String lname) {
		String FullName = fname + " " + lname;
		System.out.println("My fullName is :" + FullName);

	}

	void getAge(int age) {
		System.out.println("My Age is: " + age);
	}

	void genderType(char c) {
		System.out.println("Gender is: " + c);
	}

	void maritalStatus(String ms) {
		System.out.println("The Marital Status is:" + ms);
	}

	void relationSatus(String rstatus) {
		System.out.println("Relationship status is: " + rstatus);

	}

	void getMyDateOfBirth(String dob) {
		System.out.println("The DOB is: " + dob);
	}

	void getMyWeight(double weight) {
		System.out.println("My weight is :" + weight);
	}

	void getMyBloodGroup(char bg) {
		System.out.println("My Blood group is: " + bg);
	}

	void getMyNationality(String na) {
		System.out.println("My Nationality is: "+ na);
	}

	void getMyReligion(String re) {
		System.out.println("My religion is :" + re);
	}

	void getMyMotherTongue(String mt) {
		System.out.println("My Mother tongue:" + mt);
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		MyInfoMethods o = new MyInfoMethods();
		Scanner sc = new Scanner(System.in);
		// My fullName

		System.out.println("Enter your FirstName: ");
		String fname = sc.nextLine();
		System.out.println("Enter your LastName: ");
		String lname = sc.next();
		// My age

		System.out.println("Enter your age: ");
		int age = sc.nextInt();
		System.out.println("Enter your gender: ");
		char gender = sc.next().charAt(0);

		System.out.println("Your Marital Status: ");
		String mstatus = sc.next();

		System.out.println("Enter your relationship Status :");
		String rstatus = sc.next();

		System.out.println("Enter your DOB :");
		String dob = sc.nextLine();
		sc.nextLine();

		System.out.println("Enter you weight: ");
		double weight = sc.nextInt();

		System.out.println("Enter your BloodGroup: ");
		char Bloodgrp = sc.next().charAt(0);

		System.out.println("Enter your Nationality: ");
		String nationality = sc.next();

		System.out.println("Enter your religion: ");
		String religion = sc.next();

		System.out.println("Enter your Mothertongue: ");
		String mtongue = sc.next();

		o.fullName(fname, lname);
		o.getAge(age);
		o.genderType(gender);
		o.maritalStatus(mstatus);
		o.relationSatus(rstatus);
		o.getMyDateOfBirth(dob);
		o.getMyWeight(weight);
		o.getMyBloodGroup(Bloodgrp);
		o.getMyNationality(nationality);
		o.getMyReligion(religion);
		o.getMyMotherTongue(mtongue);

	}

}
