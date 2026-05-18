package Oct_14_15_2025.Pattern_Type3_Programs;

import java.util.Scanner;

public class Pyramid {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number of rows(even) : ");
		int n = sc.nextInt();

		System.out.println("\n--------Upper Pyramid--------");
//	        *       
//	      * * *     
//	    * * * * *   
//	  * * * * * * * 
		System.out.println();
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j < n * 2; j++) {
				if (i + j > n && j - i < n)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}

		System.out.println("\n--------Down Pyramid--------");

//		* * * * * * * 
//		  * * * * *   
//		    * * *     
//		      *      

		System.out.println();

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j < 2 * n; j++) {
				if (i <= j && i + j <= 2 * n)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}

		System.out.println("\n--------Left Pyramid--------");

		System.out.println();

		for (int i = 1; i < 2 * n; i++) {
			for (int j = 1; j <= n; j++) {
				if (i >= j && i + j <= 2 * n)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}

		System.out.println("\n--------Right Pyramid--------");

//		* * * * * * * 
//		  * * * * *   
//		    * * *     
//		      *      

		System.out.println();

		for (int i = 1; i < 2 * n; i++) {
			for (int j = 1; j <= n; j++) {
				if (i + j > n && i - j < n)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}

	}
}
