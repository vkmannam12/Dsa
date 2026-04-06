package com.Dsa;
import java.util.Stack;

public class DemoStackQueue {

    Stack<Integer> istack = new Stack<>();
    Stack<Integer> ostack = new Stack<>();

   
    public void push(int x) {
        istack.push(x);
    }
//poping
    public int pop() {

        if (ostack.isEmpty()) {

            while (!istack.isEmpty()) {
                ostack.push(istack.pop());
            }

        }
       

        return ostack.pop();
    }

    // Peeking
    public int peek() {

        if (ostack.isEmpty()) {

            while (!istack.isEmpty()) {
                ostack.push(istack.pop());
            }

        }

        return ostack.peek();
    }

  //Empty
    public boolean isEmpty() {
        return istack.isEmpty() && ostack.isEmpty();
    }

    public static void main(String[] args) {

        DemoStackQueue q = new DemoStackQueue();

        q.push(10);
        q.push(20);
        q.push(30);

        System.out.println("peek the element:"+q.peek()); 0
        System.out.println("pop element:"+q.pop());  
        System.out.println("peek:"+q.pop()); 
    }
}