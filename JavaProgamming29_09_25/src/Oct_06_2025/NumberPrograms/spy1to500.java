package Oct_06_2025.NumberPrograms;

public class spy1to500 {
	public static void main(String[] args) {
		int sum = 0;
		int pro = 1;

		for (int i = 1; i <= 500; i++) {
			for (int j = i; j > 0; j = j / 10) {
				int rem = j % 10;
				sum += rem;
				pro *= rem;

			}
			if (sum == pro) {
				System.out.print(i + " ");

			}
			sum = 0;
			pro = 1;

		}
	}
}
