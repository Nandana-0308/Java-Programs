package Oct_29_30_2025.String_Programs;

public class String_Methods {

	public static void main(String[] args) {

		String str = "Hello Java";

		// Length of the string
		System.out.println("Length: " + str.length());

		// Convert to uppercase
		System.out.println("Uppercase: " + str.toUpperCase());

		// Convert to lowercase
		System.out.println("Lowercase: " + str.toLowerCase());

		// Character at a specific index
		System.out.println("Character at index 1: " + str.charAt(1));

		// Index of a character or substring
		System.out.println("Index of 'J': " + str.indexOf('J'));

		// Substring method
		System.out.println("Substring (6 to 10): " + str.substring(6, 10));

		// Checking if string contains a word
		System.out.println("Contains \"Java\": " + str.contains("Java"));

		// Replace method
		System.out.println("Replace Java with World: " + str.replace("Java", "World"));

		// Trim method
		String str2 = "   Welcome   ";
		System.out.println("Before Trim: \"" + str2 + "\"");
		System.out.println("After Trim: \"" + str2.trim() + "\"");
	}
}
