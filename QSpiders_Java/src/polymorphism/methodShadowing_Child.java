package polymorphism;

class MS_Parent{
	static void demo() {
		System.out.println("From Parent");
	}
}
//-----------------------------------------------------
public class methodShadowing_Child extends MS_Parent {
	static void demo() {
		System.out.println("From Child");
	}
	public static void main(String[] args) {
		MS_Parent p=new methodShadowing_Child();
		p.demo();
		methodShadowing_Child c=new methodShadowing_Child();
		c.demo();
		methodShadowing_Child c=(methodShadowing_Child)p;
		c.demo();
		
	}
}
