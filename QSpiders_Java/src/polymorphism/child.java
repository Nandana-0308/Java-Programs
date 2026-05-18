package polymorphism;
public class child extends parent {
		static String name="Child";
		public static void main(String[] args) {
			System.out.println(name);//child
			child c=new child();
			c.display();
		}
		void display() {
			System.out.println(name);//child
			System.out.println(super.name);//parent
		}
	
}

//------------------------------------------------------------------------------------------------------------------------

class parent{
	static String name="Parent";
}