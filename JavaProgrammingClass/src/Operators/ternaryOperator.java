package Operators;

public class ternaryOperator {
public static void main(String[] args) {
	int res=10>3?20:3;
	System.out.println(res);
	
	
	//int res=10>3?30:"hello"; which shows type mismatch,
//	op1?op2:op3 ---- > op2 and op3 must be same data type

	int a=50;
	int b=100;
	String c=a>b?"a is Large":"b is Large";
	System.out.println(c);
	
}
}
