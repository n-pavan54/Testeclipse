package com.statements;

import java.util.Scanner;

public class SwitchWeek {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String yn = "";

		do {
			System.out.println("Enter the week name: ");
			String week = sc.next().toLowerCase();

			switch (week) {
			case "sunday" -> System.out.println("Holiday");
			case "monday" -> System.out.println("Boring day");
			case "tuesday", "wednesday", "thursday" -> System.out.println("Routine dayss");
			case "friday", "saturday" -> System.out.println("Weekend mode activated");
			default -> System.out.println("enter the name from week");
			}
			System.out.println("do you want to continue?(Y/N)");
			yn = sc.next();
		} while (yn.equalsIgnoreCase("y"));
		System.out.println("exited from the loops");
		sc.close();
	}

}
