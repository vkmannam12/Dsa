package com.Dsa;


	import java.util.Stack;

	class MinStack {

	    Stack<Integer> stack = new Stack<>();
	    Stack<Integer> minStack = new Stack<>();

	    public void push(int x) {
	        stack.push(x);

	        if(minStack.isEmpty() || x <= minStack.peek()) {
	            minStack.push(x);
	        }
	    }

	    public void pop() {
	        int removed = stack.pop();

	        if(removed == minStack.peek()) {
	            minStack.pop();
	        }
	    }

	    public int top() {
	        return stack.peek();
	    }

	    public int getMin() {
	        return minStack.peek();
	    }

	    public static void main(String[] args) {

	        MinStack s = new MinStack();

	        s.push(5);
	        s.push(3);
	        s.push(7);
	        s.push(2);

	        System.out.println("Minimum:" + s.getMin());
	        System.out.println("")

}
	}
