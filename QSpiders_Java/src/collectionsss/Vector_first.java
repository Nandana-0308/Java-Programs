package collectionsss;
import java.util.Vector;
public class Vector_first {
	public static void main(String[] args) {
		Vector v=new Vector();
		v.add(30);
		v.add(20);
		v.add('a');
		v.add(10);
		v.add(60);
		v.add("haii");
		
		System.out.println(v.contains(10));
		System.out.println(v.get(0));
		System.out.println(v.indexOf(10));
		System.out.println(v);
	}
}
