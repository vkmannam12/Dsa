package com.Dsa;

public class Sortedarray {

    public static void main(String... Luffy) {

        int nums[] = {1, 3, 5, 6};
        int target = 2;

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            if (nums[mid] == target) {
                System.out.println("Index: " + mid);
                return;
            }

            else if (nums[mid] < target) {
                left = mid + 1;
            }

            else {
                right = mid - 1;
            }
        }

        System.out.println("Insert Position: " + left);
    }
}