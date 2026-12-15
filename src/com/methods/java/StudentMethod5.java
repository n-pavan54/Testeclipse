package com.methods.java;

public class StudentMethod5 {

	void displayName(String s) {
		System.out.println("the name of the student is :" + s);
	}

	int calculateTotal(int m1, int m2, int m3) {
		return m1 + m2 + m3;
	}

	double calculateAverage(int total) {
		return total / 3.0;

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentMethod5 s1 = new StudentMethod5();
		
		s1.displayName("Pavan");
		int total = s1.calculateTotal(99, 99, 99);
		double average = s1.calculateAverage(total);
		
		System.out.println("the total marks are:" + total);
		System.out.println("the avg marks are:" + average);

	}

}
