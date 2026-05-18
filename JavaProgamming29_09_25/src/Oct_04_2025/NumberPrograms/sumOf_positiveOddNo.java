package Oct_04_2025.NumberPrograms;

public class sumOf_positiveOddNo {
	public static void main(String[] args) {
//	sum of positive odd digits from -5 to +5
//	ex: 
//  -5 -4 -3 -2 -1 0 1 2 3 4 5
//  expected output = 1+3+5=9

		int sum = 0;
		for (int i = -5; i <= 5; i++) {
			if (i > 0 && i % 2 != 0) {
				sum += i;
			}
		}
		System.out.println("Sum of positive odd numbers is " + sum);

	}
}
