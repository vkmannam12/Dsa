package com.Dsa;

import java.util.*;

public class LargestNumber {

    public static String largestNumber(int[] num) {

        String[] arr = new String[num.length];

        for(int i = 0; i < num.length; i++) {
            arr[i] = String.valueOf(num[i]);
        }

        Arrays.sort(arr, (a, b) -> (b + a).compareTo(a + b));

        StringBuilder result = new StringBuilder();

        for(String s : arr) {
            result.append(s);
        }

        return result.toString();
    }

    public static void main(String[] args) {

        int num[] = {3, 30, 34, 5, 9};

        System.out.println(largestNumber(num));
    }
}