package com.Dsa;


	public class SortTheList {

	    public static void main(String[] args) {

	        List<String> list = Arrays.asList("pie", "kiwi", "banana", "apple");

	        Collections.sort(list, (a, b) -> {
	            if (a.length() == b.length()) {
	                return a.compareTo(b); 
	            }
	            return a.length() - b.length(); 
	        });

	        System.out.println(list);
	    }
	}