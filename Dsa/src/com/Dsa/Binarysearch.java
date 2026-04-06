package com.Dsa;

public class Binarysearch {

    public static void main(String... venky) {

        int[] arr = {3, 7, 8, 9, 11, 14};
        int target = 9;

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            if (arr[mid] == target) {
                System.out.println("Element found at index: " + mid);
                return;
            }

            else if (arr[mid] < target) {
                left = mid + 1;
            }

            else {
                right = mid - 1;
            }
        }

        System.out.println("Element not found");
    }
}