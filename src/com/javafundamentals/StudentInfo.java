package com.javafundamentals;

public class StudentInfo {

	public static void main(String[] args) {
		System.out.println("Student Information");
		System.out.println("============================================");

		long StudentId = 123456789l;
		int rollno = 12423;
		short AcademicYear = 2026;
		byte subjects = (byte) 3;
		float marks1 = 80f;
		float marks2 = 80f;
		float marks3 = 80f;
		double totalmarks = marks1 + marks2 + marks3;
		float avgmarks = (float) (totalmarks / subjects);
		char grade;
		boolean status = avgmarks >= 40;

		System.out.println("Student Id: " + StudentId);
		System.out.println("Roll Number: " + rollno);
		System.out.println("Academic Year: " + AcademicYear);
		System.out.println("Subjects: " + subjects);
		System.out.println("Total Marks: " + totalmarks);
		System.out.println("Average Marks: " + avgmarks);
		if (avgmarks >= 90) {
			grade = 'A';
		} else if (avgmarks >= 80) {
			grade = 'B';
		} else if (avgmarks >= 70) {
			grade = 'C';
		} else if (avgmarks >= 60) {
			grade = 'D';
		} else {
			grade = 'F';
		}
		System.out.println("Grade : " + grade);
		if (status) {
			System.out.println("Status is Pass");
		} else {
			System.out.println("status is Fail");
		}

	}

}
