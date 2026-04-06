package com.Dsa;

public class Demo4 {
	public static boolean isPalin(String s) {
		
		int left =0;
		int right =s.length()-1;
	
		while(left<right) 
		{
			if(!Character.isLetterOrDigit(s.charAt(left)))
			{
				left++;
			}
			else if(!Character.isLetterOrDigit(s.charAt(right)))
			{
				right++;
			}
			else {
				if(Character.toLowerCase(s.charAt(left))!=Character.toLowerCase(s.charAt(right)))
				{
					return false;
				}
				right--;
				left++;
			}
		}
		return true;
	}
	public static void main(String[]args) {
		
		String s="A man,a plan,a canal :panama";
		System.out.println(Demo4. isPalind(s));
				}
			}
		
