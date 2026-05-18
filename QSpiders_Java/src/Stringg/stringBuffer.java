package Stringg;

public class stringBuffer {
	public static void main(String[] args) {
		//StringBuffer s="Hello"; this is not possible
		String s1=new String("Hai");
		//System.out.println(s.capacity());  ----- > it will not work 
		
		StringBuffer s2=new StringBuffer();
		System.out.println(s2.length());
		System.out.println(s2.capacity());  
		StringBuffer s3=new StringBuffer("Hello World");
		System.out.println(s3.length());
		System.out.println(s3.capacity());
		
		s3.append("Hai");
		s3.append(5);
		s3.append(true);
		System.out.println(s3);
		
		s3.delete(0, 3);
		System.out.println(s3);
		s3.deleteCharAt(5);
		System.out.println(s3);
		s3.setCharAt(3, 'E');
		System.out.println(s3);
		s3.replace(3, 4, "Hello");
		System.out.println(s3);
		System.out.println(s3.reverse());
		
		System.out.println();
		
		StringBuffer s4=new StringBuffer("Welcome Home Welcome");
		System.out.println(s4);
		System.out.println(s4.indexOf("e"));
		System.out.println(s4.indexOf("e",3));
		System.out.println(s4.lastIndexOf("e"));
		System.out.println(s4.lastIndexOf("e", 5));
		
		System.out.println(s4.substring(3));
		System.out.println(s4.substring(0, 3));
		
		
		
	}
}
