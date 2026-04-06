package com.Dsa;


	import java.util.*;

	public class MinWindowsubstring {

	    public static int minWindow(String s, String t) {

	        int[] count = new int[256];

	        // store frequency of characters in t
	        for(char c : t.toCharArray()) {
	            count[c]++;
	        }

	        int left = 0;
	        int minLen = Integer.MAX_VALUE;
	        int start = 0;
	        int required = t.length();

	        for(int right = 0; right < s.length(); right++) {

	            // reduce requirement when char found
	            if(count[s.charAt(right)] > 0) {
	                required--;
	            }

	            count[s.charAt(right)]--;

	            // when all chars found
	            while(required == 0) {

	                // update minimum window
	                if(right - left + 1 < minLen) {
	                    minLen = right - left + 1;
	                    start = left;
	                }

	                // shrink window
	                count[s.charAt(left)]++;

	                if(count[s.charAt(left)] > 0) {
	                    required++;
	                }

	                left++;
	            }
	        }

	        if(minLen == Integer.MAX_VALUE)
	            return 0;

	        return s.substring(start, start + minLen).length();
	    }

	    public static void main(String[] args) {

	        String s = "aebdecbcea";
	        String t = "abc";

	        System.out.println(minWindow(s, t));
	    }
	}


