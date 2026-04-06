package com.Dsa;

public class DemoDsa {
	public static int mainSub(int nums[],int K)
	{
		int maxSum=Integer.MIN_VALUE;
		
		for(int i=0;i<nums.length-k;i++)
		{
			int sum=0;
			for(int j=i;j<i+k;j++)
			{
				sum=sum+nums[j];
			}
			maxSum=Math.max(maxsum, sum);
		}
		return maxSum;
	}
	public static void main(String[]args) {
		
		int nums[]= {2,1,5,1,3,2};
		System.out.println(DemoDsa.maxSub(nums 3));
			}
	
		
	}


