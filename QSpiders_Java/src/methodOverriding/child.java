package methodOverriding;

class parent{
	void demo() {
		System.out.println("Iam from parent");
	}
}

//---------------------------------------------------------------------------------------------------------------------------------------------------

public class child extends parent {
	void demo() {
		System.out.println("Iam from child");    
	}
	public static void main(String[] args) {
		parent p=new child();  // method overriding non static object creation , method  shadowing static  variable
		p.demo();	}
}
