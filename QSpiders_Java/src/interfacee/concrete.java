// example for multilayer inheritence


package interfacee;

//abstract layer 
interface parent2{   
	void add(); //abstract methods,so no method body
	int add(int a,int b);
}

//abstract layer 
abstract class child2 implements parent2 {  
	public void add() {
		System.out.println("hai from child2");
	}
	public int add(int a,int b) {
		int res=a+b;
		return res;
		
	}
}

// implementation layer 
class concrete extends child2{
	public static void main(String[] args){
		new concrete().add();
		System.out.println(new concrete().add(2,5));
	}
}

//			interface
//               ^
//           	 |
//			  class
// 				 ^
//               |
//			  class