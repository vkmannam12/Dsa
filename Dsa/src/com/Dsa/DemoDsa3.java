package com.Dsa;

public class DemoDsa3 {
	public static void main(String []args) {
		int nums[] = {7,0,3,2,8,3,0,1,7,5};
		int size=nums.length;
		int temp=0;
		int maxIndex=-1;
		System.out.println("Before sorting:");
		for(int num:nums) {
			System.out.print(num+" ");
		}
		for(int i=0;i<size;i++) {
			maxIndex=i;
			for(int j=i+1;j<size;j++) {
			if(nums[maxIndex]>nums[j]) {

					maxIndex=j;
					
				}
			}
			temp=nums [maxIndex];
			nums[maxIndex]=nums[i];
			nums[i]=temp;
			}
		System.out.println();
		System.out.println("After sorting:");
		for(int num:nums) {
			System.out.print(num+" ");
		}
	}
}