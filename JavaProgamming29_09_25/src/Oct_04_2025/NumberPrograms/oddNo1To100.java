package Oct_04_2025.NumberPrograms;

public class oddNo1To100 {
	public static void main(String[] args) {
		// odd number between the range 1 to 100

		for (int i = 1; i <= 100; i++) {
			if (i % 2 != 0)
				System.out.print(" " + i);
		}
	}
}
