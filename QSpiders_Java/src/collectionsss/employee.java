package collectionsss;
import java.util.ArrayList;
public class employee {
	@Override   //toString method of will be override here 
	public String toString() {
		return "employee [no=" + no + ", name=" + name + ", sal=" + sal + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

	int no;
	String name;
	double sal;
	
	public employee(int no, String name, double sal) {
		super();
		this.no = no;
		this.name = name;
		this.sal = sal;
	}
	
	public static void main(String[] args) {
		ArrayList<employee> a=new ArrayList<>();
		employee e1=new employee(23,"Dingaa",45000);
		employee e2=new employee(34,"Senaa",65000);
		a.add(e1);
		a.add(e2);
		for(employee e: a ) {
			System.out.println(e);
		}

}
}

