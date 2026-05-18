package Stringg;

public class stringChar {
	public static void main(String[] args) {
		char[] c= {'d','i','n','g','a'};
		String s=new String(c);
		System.out.println(c); //dinga
		System.out.println(s); //dinga
		
		//equal to checking 
		String a="Hai";
		String b="hAI";
		String d="Hai";
		String e="Bye";
		
	//1. ==
		System.out.println(a==b); //false
	//2. equals(Object O)
		System.out.println(a.equals(b)); //false    
	// equalsIgnoreCase
		System.out.println(a.equalsIgnoreCase(b));  // ignores the case sensitivity , means not chekc if it uppercase or lower case
	//compareTo()
		System.out.println(a.compareTo(b)); // compare with characters  ASCII values 
		System.out.println(a.compareTo(e));
	}
}
