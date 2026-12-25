package com.statements;

import java.util.Scanner;

public class NestedSwitch01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String yn = "";
		do {
			System.out.println("Enter academic year:");
			int acno = sc.nextInt();

			switch (acno) {
			case 1 -> {
				System.out.println("enter the branch name:");
				String branch = sc.next().toUpperCase();
				switch (branch) {
				case "CSE" -> {
					System.out.println("===== CORE SUBJECTS IN CSE =====");
					System.out.println("1. Data Structures & Algorithms");
					System.out.println("2. Operating Systems");
					System.out.println("3. Database Management Systems (DBMS)");
					System.out.println("4. Computer Networks");
					System.out.println("5. Object-Oriented Programming (OOP)");
				}
				case "ECE" -> {
					System.out.println("===== CORE SUBJECTS IN ECE =====");
					System.out.println("1. Electronic Devices & Circuits");
					System.out.println("2. Signals and Systems");
					System.out.println("3. Digital Electronics");
					System.out.println("4. Analog & Digital Communication");
					System.out.println("5. Electromagnetic Theory");
				}

				default -> System.out.println("enter valid branch");
				}
			}
			case 2 -> {
				System.out.println("enter the branch name:");
				String branch = sc.next().toUpperCase();
				switch (branch) {
				case "CSE" -> {
					System.out.println("===== CORE SUBJECTS IN CSE (Part 2) =====");
					System.out.println("1. Theory of Computation");
					System.out.println("2. Compiler Design");
					System.out.println("3. Software Engineering");
					System.out.println("4. Computer Organization & Architecture");
					System.out.println("5. Artificial Intelligence & Machine Learning");
				}
				case "ECE" -> {
					System.out.println("===== CORE SUBJECTS IN ECE (Part 2) =====");
					System.out.println("1. Control Systems");
					System.out.println("2. Digital Signal Processing (DSP)");
					System.out.println("3. VLSI Design");
					System.out.println("4. Antennas & Wave Propagation");
					System.out.println("5. Microprocessors & Microcontrollers");

				}
				default -> System.out.println("enter valid branch");
				}
			}
			default -> System.out.println("choose correct academic number");
			}
			System.out.println("do you want to continue!");
			yn = sc.next();

		} while (yn.equalsIgnoreCase("y"));
		System.out.println("Exited!");
	}

}
