package com.statements;

import java.util.Scanner;

public class SwitchYeild {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();

		int result = switch (s) {
		case "sunday" -> {
			System.out.println("Holiday");
			yield 1;
		}
		case "monday" -> {
			System.out.println("Boring day");
			yield 2;
		}
		case "tuesday" -> {
			System.out.println("routine");
			yield 3;

		}

		default -> {
			System.out.println("recheck and enter the correct week day!");
			yield 0;
		}
		};
		System.out.println("returned value:" + result);

	}

}
