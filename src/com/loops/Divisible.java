package com.loops;

public class Divisible {
	static int divisible() {
		int count = 0;
		for (int i = 1; i <= 100; i++) {
			if (i % 3 == 0) {
				count++;
			}
		}
		return count;
	}

	public static void main(String[] args) {
		int rs = divisible();
		System.out.println(rs);
	}

}
