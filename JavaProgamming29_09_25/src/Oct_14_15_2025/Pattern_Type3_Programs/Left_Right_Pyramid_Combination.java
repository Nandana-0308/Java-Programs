package Oct_14_15_2025.Pattern_Type3_Programs;

import java.util.Scanner;

public class Left_Right_Pyramid_Combination {

//	*           * 
//	* *       * * 
//	* * *   * * * 
//	* * * * * * * 
//	* * *   * * * 
//	* *       * * 
//	*           * 

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n = sc.nextInt();

		for (int i = 1; i < 2 * n; i++) {
			for (int j = 1; j < 2 * n; j++) {
				if (i >= j && i + j <= 2 * n || i + j >= 2 * n && i <= j)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}
	}
}
