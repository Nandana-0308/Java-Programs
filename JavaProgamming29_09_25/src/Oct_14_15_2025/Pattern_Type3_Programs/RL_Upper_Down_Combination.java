package Oct_14_15_2025.Pattern_Type3_Programs;

import java.util.Scanner;

public class RL_Upper_Down_Combination {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the number  for Rows : ");
		int n = sc.nextInt();

		System.out.println("\n\t Left Upper & Right Upper Combination ");

//		*           * 
//		* *       * * 
//		* * *   * * * 
//		* * * * * * * 

		System.out.println();
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n * 2 - 1; j++) {
				if (i >= j || i + j >= n * 2)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}

		System.out.println("____________________________________________________________________________________");
		System.out.println("\n\t Left Down & Right Down Combination ");

//		* * * * * * * 
//		* * *   * * * 
//		* *       * * 
//		*           * 

		System.out.println();
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n * 2 - 1; j++) {
				if (i + j <= n + 1 || j - i >= n - 1)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}

	}
}