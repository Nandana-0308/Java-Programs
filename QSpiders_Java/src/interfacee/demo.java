package interfacee;

public interface demo {
	
	static int i=10;   // reinitialization is not possible in interface , by default it has a final modiifier
	int j=19;
	abstract void test();
	public static void main(String[] args) {
		i=12; //not possible
		System.out.println(i);
		System.out.println(j);
		
	}
	
}
