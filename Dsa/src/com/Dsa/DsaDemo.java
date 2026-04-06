package com.Dsa;

import java.util.Stack;

public class DsaDemo {
	public static void main(String...venky) {
		Stack<Integer> st= new Stack();
		
		st.push(78);
		st.push(19);
		st.push(63);
		st.push(82);
		st.push(25);
		st.push(84);
		
		System.out.println("size of the stack :"+st.size());
		
		System.out.println("top element:"+ st.peek());
		System.out.println("search element: "+ st.search(25));
		System.out.println("remove element:" +st.pop());
		System.out.println("find is empty or not: " + st.isEmpty());
}

}
