package abstraction;

abstract class test {
 abstract void add(int a,int b);
}

//abstract class

class arith extends test{
	public static void main(String[] args) {
	System.out.println(sub(8,5));
	arith c= new arith();
	c.add(4,5);
		
	}
	  void add(int a,int b) {
		  System.out.println(a+b);
	}
	
	static int sub(int a , int b) {
		return a-b;
	}
}