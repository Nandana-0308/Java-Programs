package abstraction;

abstract class demo{
	int i;
	void disc() {
		System.out.println("From abstract classs");
	}
}


public class test extends demo {
	public static void main(String[] args) {
		test t=new test();
		t.disc();
		new test().disc(); //dirctly in 
		demo d=new test();  // upcasting
		d.disc();
		System.out.println(d.i);
		
		
	}
}
