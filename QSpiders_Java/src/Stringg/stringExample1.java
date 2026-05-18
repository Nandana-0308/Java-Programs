package Stringg;

public class stringExample1 {
	public static void main(String[] args) {
		String s1="hai";
		String s2="bye";
		String s3="hai";
		System.out.println(s1==s2);//false
		System.out.println(s2==s3);//false
		System.out.println(s1.equals(s3));//true
		
		String s4=new String("Java");
		String s5="Java";
		String s6=new String("Java");
		System.out.println(s4==s5); //false
		System.out.println(s4.equals(s5));//true
		System.out.println(s4==s6);//false
		System.out.println(s4.equals(s6)); //true
	}
}
