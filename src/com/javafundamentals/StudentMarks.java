package com.javafundamentals;

public class StudentMarks {
	
	int totalMarks(int Maths,int physics,int chemistry) {
		 int total=Maths+physics+chemistry;
		 return total;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StudentMarks s= new StudentMarks();
		
		int total=s.totalMarks(100,99,99);
		double avg=total/3;
		
		System.out.println("the total marks are: "+total);
		System.out.println("the average marks are: "+avg);
	}

}
