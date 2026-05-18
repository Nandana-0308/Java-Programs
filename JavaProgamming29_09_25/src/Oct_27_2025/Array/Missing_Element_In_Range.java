package Oct_27_2025.Array;

public class Missing_Element_In_Range {
	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5, 6, 7, 8, 10 };
		int st = a[0], en = a[a.length - 1];

		// sum if ele from st to en
		int sum1 = 0;
		for (int i = st; i <= en; i++) {
			sum1 += i;
		}

		// sum of array elements
		int sum2 = 0;
		for (int i = 0; i < a.length; i++) {
			sum2 += a[i];
		}
		int mis = sum1 - sum2;
		System.out.println("Missing element : " + mis);

	}
}
