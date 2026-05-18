package Oct_14_15_2025.Pattern_Type3_Programs;

import java.util.Scanner;

public class trial_PyRamid {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number of rows(even) : ");
		int n = sc.nextInt();

		System.out.println("\n\tDown Triangle");

//		* * * * * * * 
//		  * * * * *   
//		    * * *     
//		      *       

		System.out.println();

		int front = 0;
		int end = n * 2;

		for (int i = n; i >= 1; i--) {
			front += 1;
			end -= 1;

			for (int j = 1; j <= n * 2 - 1; j++) {
				if (j >= front && j <= end)
					System.out.print("* ");

				else
					System.out.print("  ");

			}
			System.out.println();
		}

		System.out.println("__________________________________________________________________________________");

		System.out.println("\n\tUp Triangle ");

//		      *       
//		    * * *     
//		  * * * * *   
//		* * * * * * * 

		System.out.println();
		front = n + 1;
		end = n - 1;

		for (int i = 1; i <= n; i++) {
			front -= 1;
			end += 1;

			for (int j = 1; j <= n * 2 - 1; j++) {
				if (j >= front && j <= end)
					System.out.print("* ");

				else
					System.out.print("  ");

			}
			System.out.println();
		}

	}
}
