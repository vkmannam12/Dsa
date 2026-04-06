package com.Dsa;

public class MaxSubarrayK {
    public static void main(String[] args) {
        int arr[] = {2,1,5,1,3,2};
        int k = 3;

        for(int i = 0; i <= arr.length - k; i++) {
            int max = arr[i];
            
            for(int j = 1; j < k; j++) {
                if(arr[i+j] > max) {
                    max = arr[i+j];
                }
            }
            
            System.out.print(max + " ");
        }
    }
}