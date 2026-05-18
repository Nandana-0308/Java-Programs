package collectionsss;

import java.util.Stack;

public class Stack_first {

	public static void main(String[] args) {
		Stack s=new Stack();
		s.add(30);
		s.add(120);
		s.add(100);
		s.add('a');
		s.add(400);
		System.out.println("Initial Stack : " +s);
		s.push("Haiii");
		s.push(140);
		System.out.println("Stack after pushing two values : " + s);
		s.pop();
		System.out.println("Stack after removing the value form top : " + s);
		System.out.println("Value in the top of the stack : " +s.peek());
		System.out.println("" + s.empty());  // check if the stack is empty or not 
		System.out.println("" + s.search('a'));
		
		

	}

}
