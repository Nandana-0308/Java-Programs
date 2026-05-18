package collectionsss;
import java.util.ArrayList;
import java.util.Objects;

 class student{
	@Override    // overriding the equals method because contains
	public int hashCode() {
		return Objects.hash(name, no);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		student other = (student) obj;
		return Objects.equals(name, other.name) && no == other.no;
	}
	private int no;
	private String name;
	public student(int no, String name) {
		super();
		this.no = no;
		this.name = name;
	}
	public int getNo() {
		return no;
	}
	public void setNo(int no) {
		this.no = no;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
	
}

public class studentDriver {
	public static void main(String[] args) {
	ArrayList a=new ArrayList();
	a.add(new student(101,"Dingaa"));
	a.add(new student (102,"Senaa"));
	a.add(new student(103,"Esa"));
	a.add(new student(104,"john"));
	
	student keyElement=new student(101,"Dingaa");
	
	System.out.println(a.contains(keyElement));
	
	if(a.contains(keyElement)) {
		System.out.println(keyElement.getName() + "is present inside the collection");
	}
	else {
		System.out.println(keyElement.getName() + "is not present inside the collection");
	}
}
}
