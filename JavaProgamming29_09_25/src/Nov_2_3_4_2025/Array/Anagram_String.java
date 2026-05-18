package Nov_2_3_4_2025.Array;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram_String {

// 			steps 
//	count words 
//	make first letter of each char  to uppercase 
//	find occurence of each word in string 
//	print non repeated word from string 
//	reverse each word from string

	public static void main(String[] args) {
		// An anagram string is a string formed by rearranging the letters of another
		// string, using all the original letters exactly once

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the first string : ");
		String first = sc.next();

		System.out.println("Enter the second string : ");
		String second = sc.next();

		char[] a = first.toCharArray();
		char[] b = second.toCharArray();

//-------------------------------------------------------------------------------
//without sort method 

//		boolean set = false;
//		if (a.length == b.length) {
//			for (int i = 0; i < a.length; i++) {
//				for (int j = 0; j < b.length; j++) {
//					if (a[i] == b[j]) {
//						set = true;
//						break;
//					}
//					set = false;
//				}
//			}
//			if (set == true)
//				System.out.println("Anagram");
//			else
//				System.out.println("Not Anagram");
//		} else
//			System.out.println("Not Anagram");

//----------------------------------------------------------------------------------------
		Arrays.sort(a);
		Arrays.sort(b);

		String s1 = new String(a);
		// System.out.println(s1);
		String s2 = new String(b);
		// System.out.println(s2);

		if (s1.equals(s2))
			System.out.println("Anagram");
		else
			System.out.println("Not Anagram");

	}
}
