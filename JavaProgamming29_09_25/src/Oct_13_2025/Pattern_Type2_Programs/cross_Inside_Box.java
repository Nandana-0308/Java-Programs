package Oct_13_2025.Pattern_Type2_Programs;

import java.util.Scanner;

public class cross_Inside_Box {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();

//		* * * * * * * * * 
//		* *           * * 
//		*   *       *   * 
//		*     *   *     * 
//		*       *       * 
//		*     *   *     * 
//		*   *       *   * 
//		* *           * * 
//		* * * * * * * * * 

		System.out.println("\n\n\t\tCross Inside a Box");
		System.out.print("\n");
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (i == 0 || j == 0 || i == j || i == (n - 1) || j == (n - 1) || i + j == (n - 1))
					System.out.print("* ");
				else
					System.out.print("  ");

			}
			System.out.println();
		}
	}
}
