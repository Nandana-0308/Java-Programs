package Oct_14_15_2025.Pattern_Type3_Programs;

import java.util.Scanner;

public class Left_Right_Upper_Down_Triangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the  a number for Row & Column : ");
		int n = sc.nextInt();

		System.out.println("\n\tLeft Upper Triangle");

//		*         
//		* *       
//		* * *     
//		* * * *   
//		* * * * * 

		System.out.println();
		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= i; j++) {
//				System.out.print("* ");
//			}
//			System.out.println();

			// or

			for (int j = 1; j <= n; j++) {
				if (i >= j)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();

		}
		System.out.println("_____________________________________________________________________________________");

		System.out.println("\n\tRight Upper Triangle");

//	        * 
//	      * * 
//	    * * * 
//	  * * * * 
//	* * * * * 

		System.out.println();

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n; j++) {
				if (i + j > n)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();

		}

		System.out.println("_____________________________________________________________________________________");

		System.out.println("\n\tLeft down Triangle");

//		* * * * * 
//		* * * *   
//		* * *     
//		* *       
//		*    
//		
		System.out.println();

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n; j++) {
				if (i + j <= n + 1)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();

		}

		System.out.println("_____________________________________________________________________________________");

		System.out.println("\n\tRight down Triangle");

//		* * * * * 
//		  * * * * 
//		    * * * 
//		      * * 
//		        * 

		System.out.println();

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n; j++) {
				if (i <= j)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();

		}

	}
}
