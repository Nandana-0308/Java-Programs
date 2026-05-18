package Nov_05_2025_Test;

import java.util.Arrays;

public class Prime_In_Range {
	public static void main(String[] args) {
		int position = 0;
		int[] a = new int[10];
		for (int i = 1; i <= 100; i++) {
			int c = 0;
			for (int j = 1; j <= i; j++) {
				if (i % j == 0)
					c++;
			}
			if (c == 2 && position < 10) {
				a[position] = i;
				position++;

			}

		}
		System.out.println(Arrays.toString(a));
	}
}
