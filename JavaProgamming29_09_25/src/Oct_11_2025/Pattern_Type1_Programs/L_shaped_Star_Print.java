package Oct_11_2025.Pattern_Type1_Programs;

public class L_shaped_Star_Print {
	public static void main(String[] args) {
		// 4X4
		System.out.println("-------L-shap--------");

//		         L-Shap       like
//
//		                     *
//		                     *
//		                     *
//		                     * * * *

		for (int i = 1; i <= 4; i++) {
			for (int j = 1; j <= 4; j++) {
				if (j == 1 || i == 4) {
					System.out.print("* ");
				}
			}
			System.out.println();
		}

//       Opposite  L-Shap          like
//
//        								*
//        								*
//										*
//								  * * * *

		System.out.println("-------Opposite L-shap--------");
		for (int i = 1; i <= 4; i++) {
			for (int j = 1; j <= 4; j++) {
				if (j == 4 || i == 4) {
					System.out.print("* ");
				} else {
					System.out.print("  "); // if 2 spaces is not mentioned the column will be go to the left side ,
					// 2place = 1 space is for to align with * , 2nd space is for to align with the
					// splace mentioned in each row
				}
			}
			System.out.println();
		}

//      Inverted  L-Shap          like
//
//								 * * * *
//								 *
//								 *
//								 *

		System.out.println("-------Inverted L-shap--------");
		for (int i = 1; i <= 4; i++) {
			for (int j = 1; j <= 4; j++) {
				if (j == 1 || i == 1) {
					System.out.print("* ");
				}
			}
			System.out.println();
		}

	}
}
