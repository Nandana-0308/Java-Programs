package polymorphism;

public class test {
	int a=20;
	public static void main(String[] args) {
		int a=15;
		System.out.println(a);
		test t= new test();
		System.out.println(t.a);//20
		t.display();
	}
	
	void display() {
		System.out.println(a);//20
	}

}
