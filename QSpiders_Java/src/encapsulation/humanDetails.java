package encapsulation;

class human{
	private String name;
	private int age;
	
	public  void setName(String n) {
		name=n;
	}
	public void setAge(int a) {
		age=a;
	}
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
}


public class humanDetails {
	public static void main(String[] args) {
		humanDetails hd=new humanDetails();
		hd.setName("ABC");
		hd.setAge(20);
		System.out.println(hd.getName());
	}
}
