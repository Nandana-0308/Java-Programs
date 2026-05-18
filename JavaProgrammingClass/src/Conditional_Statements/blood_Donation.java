package Conditional_Statements;

import java.util.Scanner;
public class blood_Donation {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int age;
		int weight;
		System.out.println("Enter your age : ");
		age=sc.nextInt();
		
		System.out.println("Enter your weight : ");
		weight=sc.nextInt();
		if(age>=18  && weight>=45) {
			System.out.println("The person is Eligible for donate blood");
		}
		else {
			System.out.println("The person is not eligible for donate blood");
		}
	}
}


