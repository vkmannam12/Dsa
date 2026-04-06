package com.Dsa;

public class SmallestSubarray {

    public static void main(String[] args) {

        int arr[] = {2,1,5,2,3,2};
        int target = 7;

        int windowStart = 0;
        int sum = 0;
        int minLength = Integer.MAX_VALUE;

        for(int windowEnd = 0; windowEnd < arr.length; windowEnd++) {

            sum = sum + arr[windowEnd];

            while(sum >= target) {

                minLength = Math.min(minLength, windowEnd - windowStart + 1);

                sum = sum - arr[windowStart];
                windowStart++;
            }
        }

        System.out.println(minLength);
    }
}