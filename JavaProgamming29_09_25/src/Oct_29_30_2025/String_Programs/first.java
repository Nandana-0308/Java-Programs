package Oct_29_30_2025.String_Programs;

public class first {
	public static void main(String[] args) {

//  charAt(int index) --- based on index we can fetch each characters 
		String s = "hellooiii";
		char c = s.charAt(0);
		System.out.println("Character at 0th index " + c);
		c = s.charAt(3);
		System.out.println("Character at 3rd index " + c);
		System.out.println("Character at 7th index " + s.charAt(7));
		System.out.println("\n Using for loop ");
		// using loop accessing the characters

		int i = 0;
		while (i < s.length()) {
			System.out.println("Character at " + i + " is " + s.charAt(i));
			i++;
		}
	}
}
