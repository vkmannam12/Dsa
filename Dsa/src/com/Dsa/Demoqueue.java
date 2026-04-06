package com.Dsa;

import java.util.Queue;
import java.util.LinkedList;

	public class Demoqueue {
	    public static void main(String[] args) {

	        Queue<Integer> q = new LinkedList<>();

	        // INSERTING ELEMENTS
	        q.add(34);
	        q.add(89);
	        q.offer(64);
	        q.offer(63);
	        q.add(53);
	        q.offer(83);

	        System.out.println("all elements : " + q);

	        System.out.println("remove elements : " + q.poll());

	        System.out.println("remove element : " + q.remove());

	        System.out.println("fetch element : " + q.peek());

	        System.out.println("fetch element : " + q.element());

	        System.out.println("print elements : " + q);

	        System.out.println("is empty : " + q.isEmpty());

	        System.out.println("size is : " + q.size());
	    }
	}