package com.loops;

public class SumofMultiples {
	static int sumofmultiple() {
		int sum = 0;
		for (int i = 1; i <= 100; i++) {
			if (i % 5 == 0) {
				sum += i;
			}
		}
		return sum;
	}

	public static void main(String[] args) {
		int sum = sumofmultiple();
		System.out.println(sum);
	}

}
