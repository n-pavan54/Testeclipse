package com.javafundamentals;

public class StudentMarks {

	int totalMarks(int Maths, int physics, int chemistry) {
		int total = Maths + physics + chemistry;
		return total;

	}

	double averageMarks(double d) {
		d = d / 3;
		return d;

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StudentMarks s = new StudentMarks();

		int total = s.totalMarks(99, 98, 97);
		double avg = s.averageMarks(total);

		System.out.println("the total marks are: " + total);
		System.out.println("the average marks are: " + avg);
	}

}
