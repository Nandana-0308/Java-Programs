package interfacee;

interface parent {
	static int j=20;
	public static void test() {
		System.out.println("Hai from parent");
	}
	
}


interface child extends parent{
	static int  i=30;
	public static void demo() {
		System.out.println("This is from child of parent");
	}
	public static void main(String[] args) {
		System.out.println(i);
		System.out.println(child.j);
		demo();
		parent.test();
	}
}