package Oct_11_2025.Pattern_Type1_Programs;

public class starPrinting {
	public static void main(String[] args) {
		System.out.println("in the same line/row wise");
		for (int i = 0; i < 5; i++) {
			System.out.print("*  ");
		}

		System.out.println("\n__________________________________________________\n\nColumn wise \n");
		for (int i = 0; i < 5; i++) {
			System.out.println("*  ");
		}

		System.out.println("__________________________________________________\n\nrow and column together \r\n"
				+ "no of rows =5 no of columns=6\n");

		for (int i = 0; i < 5; i++) {
			for (int j = 1; j <= 6; j++) {
				System.out.print("*  ");
			}
			System.out.println(); // or \n can use
		}
	}
}
