package basics;

public class ASCII_Value_loop {
	public static void main(String[] args) {

		System.out.println("\n Capital letters \n");
		for (char ch = 'A'; ch <= 'Z'; ch++) {
			System.out.println(ch + " -> " + (int) ch);
		}

		System.out.println("\nSmall letters \n");

		for (char ch = 'a'; ch <= 'z'; ch++) {
			System.out.println(ch + " -> " + (int) ch);
		}
	}
}
