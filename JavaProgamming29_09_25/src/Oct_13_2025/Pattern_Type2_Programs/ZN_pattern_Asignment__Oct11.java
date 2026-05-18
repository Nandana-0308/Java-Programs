package Oct_13_2025.Pattern_Type2_Programs;

import java.util.Scanner;

public class ZN_pattern_Asignment__Oct11 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();

//			* * * *
//			     *
//			   *
//			 * * * *
		System.out.println("\n\n\t\tZ Shape");
		System.out.print("\n\n");
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (i == 0 || i == (n - 1) || i + j == (n - 1))
					System.out.print("* ");
				else
					System.out.print("  ");

			}
			System.out.println();
		}

// ___________________________________________________________________________________________________
		System.out.println("\n\n_____________________________________________________________________");
		System.out.println("\n\n\t\tN Shape");
		System.out.print("\n\n");
//		
//			*     *
//			* *   *
//			*   * *
//			*     *

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (j == 0 || j == (n - 1) || i == j)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}

// ___________________________________________________________________________________________________

		System.out.println("\n\n_____________________________________________________________________");
		System.out.println("\n\n\t\tReverse Z Shape");
		System.out.print("\n\n");
//		
//			* * * *
//			  *   
//			    * 
//			* * * * 

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (i == 0 || i == (n - 1) || i == j)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}

	}

}
