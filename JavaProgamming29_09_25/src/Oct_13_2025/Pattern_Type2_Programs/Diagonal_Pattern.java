package Oct_13_2025.Pattern_Type2_Programs;

public class Diagonal_Pattern {
	public static void main(String[] args) {

		System.out.println("\t\tPrimary Diagonal");
//Primary Diagonal 
//	*
//	  *
//	    *
//	      *

		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				if (i == j)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}

//________________________________________________________________________________________________________________
		System.out.println(
				"\n\n______________________________________________________________________________________________________________");
		System.out.println("\n\n\t\tSecondary Diagonal");

//Secondary Diagonal 
//                *
//              *
//            *
//          *

		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 4; j++) {
				if (i + j == 3) // because it is start from 0 to 3 (0+3=3),
					// if it start from 1 to 4 , then 1+4=5 ie I+j==5
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}

	}
}