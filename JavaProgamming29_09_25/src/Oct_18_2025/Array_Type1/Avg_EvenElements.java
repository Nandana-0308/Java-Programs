package Oct_18_2025.Array_Type1;

public class Avg_EvenElements {
	public static void main(String[] args) {
		int[] a = { 12, 21, 42, 62, 8, 3 };
		int c = 0;
		double sum = 0;
		for (int i = 0; i < a.length; i++) {
			if (a[i] % 2 == 0) {
				sum += a[i];
				c++;
			}
		}
		double avg = sum / c;
		System.out.println(avg);
	}
}
