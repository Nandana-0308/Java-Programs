package basics;

import java.util.Scanner;

public class ifElse_programs {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

// 1. )WAJP find given number is positive or negative 
//		I/p:-  4    O/p:-Positive number
//		I/p:-  -21   O/p:-Negative number

//
//		System.out.println("Enter the number : ");
//		int num = sc.nextInt();
//
//		if (num > 0) {
//			System.out.println("positive number");
//		} else {
//			System.out.println("negative number");
//
//		}

// 2.WAJP find largest among two number
//		I/p:-10,20   O/p: 20

//		System.out.println("Enter the first number");
//		int num1 = sc.nextInt();
//		System.out.println("Enter the second number");
//		int num2 = sc.nextInt();
//
//		if (num1 > num2) {
//			System.out.println("The gretest number is " + num1);
//		} else {
//			System.out.println("The gretest number is :" + num2);
//		}

// 3.	WAJP check given number is even or odd 
//		I/p:-4   O/p:Even number
//		I/p:-9   O/p:-Oddnumber

//		System.out.println("Enter the number");
//		int num = sc.nextInt();
//
//		if (num % 2 == 0) {
//			System.out.println("Even number");
//		} else {
//			System.out.println("Odd number");
//		}

// 4. WAJP check whether the given number is divisible by 5 or not
//		I/p:-25     O/p:-Given number is divisible by 5
//		I/p:-14    O/p:-Given number is not divisible by 5

//		System.out.println("Enter the number");
//		int num = sc.nextInt();
//
//		if (num % 5 == 0) {
//			System.out.println("Given number is divisible by 5");
//		} else {
//			System.out.println("Given number is not divisible by 5");
//		}
//		

// 5. Tom wants buy a Tshirt,tom tshirt size is small and  tshirt price should less than or equal to 1000
//		i/p char size='s'; int price =900;
//		o/p:  eligible to buy
//
//		i/p:  size=’l’ , price=800;
//		o/p: not eligible to buy

		System.out.println("Enter the  size of the tshirt (small=> S/s , Large=> L/l , Medium M/m) : ");
		char size = sc.next().charAt(0);
		System.out.println("Enter the price accepted : ");
		int price = sc.nextInt();

		if ((size == 'S' || size == 's') && price <= 1000) {
			System.out.println("Eligible to buy ");
		} else {
			System.out.println("Not eligible to but");
		}
	}
}
