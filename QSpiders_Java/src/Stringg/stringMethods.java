package Stringg;

public class stringMethods {
	public static void main(String[] args) {
		String s1="Hai";
		String s2="Bye";
		System.out.println("Length of s1 " +s1.length() + ", Length of s2 " + s2.length());
		System.out.println("Concatate s1 and s2 :" + s1.concat(s2));
		
		 s1="Hello Word"; // the s1 will be rewrite , whenever we rewrite the variable it will create an new object and reference will be stored to that perticular varriable 
		 // for example initially- String  s1 = "Hai" have the  object reference 0x1 in s1  , but when s1= "Hello Word" -  a new object will be created with reference 0x2 , and this object reference 
		 //will be given into the String s1 variable  and the old connection between the s1 and the first object reference 0x1 will be distroyed .
		System.out.println("The 4th letter  in s1 :" + s1.charAt(2));
		
		s2="He";
		String s3="ord";
		System.out.println(s1.startsWith(s2));
		System.out.println(s1.startsWith(s3));
		
		System.out.println(s1.endsWith(s3));
		System.out.println(s1.endsWith(s2));
		
		s1="HaiIII woRLd";
		System.out.println("String in Uppercase :" + s1.toUpperCase());
		System.out.println("String in LowerCase :" + s1.toLowerCase());
		
		System.out.println("index of  R in s1(First occurance of R in s1):" +s1.indexOf("R"));  //first occurrence of the given string 
		 s2="aiII";
		 s3="I";
		 System.out.println("index of s2 in s1 :" +s1.indexOf(s2));
		 System.out.println("index of s3 in s1 :" +s1.indexOf(s2));
		 
		 System.out.println("Last occurance s3 in s1 :" +s1.lastIndexOf(s3) );  // last occurrence of I in s1
		 
		 s1="Malayalam";
		 System.out.println("Replace the characters in the string s1 :"+ s1.replace('a', 'e')  );
		 
		 s2="ala";
		 s3="k";
		 System.out.println("Replace a string in the string s1 :"+ s1.replace(s2, s3));
		 
		 s1="Hellooo Java";
		 System.out.println("Sub String from the mentioned index : "+s1.substring(5));
		 System.out.println("String from the mentioned indices : " +s1.substring(2,8));
		 
		 s1="HaiIIi";
		 s2="Haiiii";
		 System.out.println("Compare the 2 strings by comparing the Case : "+s1.compareTo(s2));
		 System.out.println("Compare the 2 strings by considering the case : "+s1.compareToIgnoreCase(s2));
		 
		 System.out.println("Check the 2 strings are equal by considering the case  : "+s1.equals(s2));
		 System.out.println("Check the 2 strings are equal by considering the case  : "+s1.equalsIgnoreCase(s2));
		 
		 
		 //trim() and split
		 
		 s1="                                   Iam Dingaaaaaaaa   Here , where are youu      ";
		 System.out.println("The s1 string before removing the space from the left most side and right most side : " + s1);
		 System.out.println("The s1 string after removing the spaces : " +s1.trim());
		 
		 s2="Here";
		 System.out.println("spliting the s2 from s1 :" +s1.split(s2));
		 String[] s3=s2.split("Here");
		 System.out.println(s[2]);
		 
	}
}
