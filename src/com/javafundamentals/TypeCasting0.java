package com.javafundamentals;

public class TypeCasting0 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int total_marks=1000;
		int obtain_marks=899;
		double percentage=((double)obtain_marks/total_marks)*100;
		double Bonus_score=8.9 ;
		int roundedBonus=(int)Bonus_score;
		System.out.println(percentage);
		System.out.println(Bonus_score);
		System.out.println(roundedBonus);

	}

}
