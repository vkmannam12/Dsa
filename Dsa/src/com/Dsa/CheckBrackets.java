package com.Dsa;


import java.util.Stack;


public class CheckBrackets {

	

	    public static boolean isBalanced(String s) {
	        Stack<Character> stack = new Stack<>();

	        for(char ch : s.toCharArray()) {

	            if(ch == '(' || ch == '{' || ch == '[') {
	                stack.push(ch);
	            }
	            else if(ch == ')' || ch == '}' || ch == ']') {

	                if(stack.isEmpty()) return false;

	                char top = stack.pop();

	                if((ch == ')' && top != '(') ||
	                   (ch == '}' && top != '{') ||
	                   (ch == ']' && top != '[')) {
	                    return false;
	                }
	            }
	        }

	        return stack.isEmpty();
	    }

	    public static void main(String[] args) {
	        String s = "{[()]}";

	        if(isBalanced(s)) {
	            System.out.println("All brackets are same / balanced");
	            }
	        else {
	            System.out.println("Not balanced");
	        }
	        String s1 =  "[{()[}()]";
	        if(isBalanced(s1)) {
	        	System.out.println("all brackets sre same / balannced");
	        }
	        else {
	        	System.out.println("not balanced");
	        }
	    }
	}