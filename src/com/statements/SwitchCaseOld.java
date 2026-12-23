package com.statements;

import java.util.Scanner;

public class SwitchCaseOld {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		

		char yn;
		
		do {
			System.out.println("Choose the jersey number below!!");
			
			System.out.println("1.\n"+"2.\n"+"3.\n"+"4.\n"+5);
			
			int jersey_number=sc.nextInt();
			
			switch(jersey_number) {
			
			case 1:
				System.out.println("Its Classy KL");
				System.out.println("The flickShot King");
				break;
			case 2:
				System.out.println("Arshdeep Singh--Arshh");
				System.out.println("Wicket Breaker:");
				break;
			case 3:
				System.out.println("Yuzvendra Chahal--Yuzii");
				System.out.println("Spin Wizard");
				break;
			case 4:
				System.out.println("Nattuuu");
				System.out.println("Yorker king");
				break;
			case 5:
				System.out.println("Gautam Gambhir");
				System.out.println("Big match player");
				break;
			default:
				System.out.println("out of the range !!");
			}
			System.out.println("Do You want to continue??(Y/N");
			yn=sc.next().charAt(0);
			
		}while(yn=='y');
		
		System.out.println("Exited from the menu");

		sc.close();

	}

}
