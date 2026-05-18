package Oct_16_2025.Number_Pattern_Programs;

import java.util.Scanner;

public class zero_One {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();

//		1 1 1 1 
//		0 0 0 0 
//		1 1 1 1 
//		0 0 0 0 

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n; j++) {
				if (i % 2 == 0)
					System.out.print("0 ");
				else
					System.out.print("1 ");
			}
			System.out.println();
		}

		System.out.println("----------------------------------------------");

//		1 
//		0 0 
//		1 1 1 
//		0 0 0 0

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				if (i % 2 == 0)
					System.out.print("0 ");
				else
					System.out.print("1 ");
			}
			System.out.println();
		}

		System.out.println("----------------------------------------------");

//		1 
//		1 2 
//		1 2 3 
//		1 2 3 4 

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(j + " ");
			}
			System.out.println();
		}

		System.out.println("----------------------------------------------");

//		4 4 4 4 
//		3 3 3 
//		2 2 
//		1 

		int val = n;
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= val; j++) {
				System.out.print(val + " ");
			}
			val--;

			System.out.println();
		}

		System.out.println("----------------------------------------------");

//		      1       
//		    1 2 3     
//		  1 2 3 4 5   
//		1 2 3 4 5 6 7 

		for (int i = 1; i <= n; i++) {
			val = 1;
			for (int j = 1; j < 2 * n; j++) {
				if (i + j > n && j - i < n) {
					System.out.print(val + " ");
					val++;
				} else
					System.out.print("  ");

			}

			System.out.println();
		}

		System.out.println("----------------------------------------------");

		val = n;
		for (int i = 1; i <= n; i++) {

			for (int j = 1; j < 2 * n; j++) {
				if (i <= j && i + j <= 2 * n) {
					System.out.print(val + " ");

				} else
					System.out.print("  ");

			}
			val--;

			System.out.println();
		}

		System.out.println("----------------------------------------------");

		for (int i = 1; i <= 2 * n; i++) {

			for (int j = 1; j < n; j++) {
				if (i + j > n) {
					System.out.print(i + " ");

				} else
					System.out.print("  ");

			}

			System.out.println();
		}

	}
}
