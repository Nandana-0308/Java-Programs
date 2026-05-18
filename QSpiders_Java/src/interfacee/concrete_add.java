package interfacee;
interface parent1{
	void add();
	int add(int a,int b);
}

abstract class child1 implements parent1{
	public void add()  {
		System.out.println("hai");
	}
	public int add(int a,int b) {
		int res=a+b;
		return res;
	}
}
public class concrete_add extends child1 {
	public static void main(String[] args) {
		new concrete().add();
		System.out.println(new concrete().add(2, 5));
	}
}
