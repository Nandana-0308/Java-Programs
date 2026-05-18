package Oct_06_2025.NumberPrograms;

public class primeNumber_Range1To100 {
	public static void main(String[] args) {
		System.out.println("Prime Numbers between 1 to 100 ");
		for (int i = 1; i <= 100; i++) {
			int c = 0;

			int j = 1;
			while (j <= i) {
				if (i % j == 0)
					c++;
				j++;
			}
			if (c == 2) {
				System.out.print(i + "  ");
			}
		}
	}
}
