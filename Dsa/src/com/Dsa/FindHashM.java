package com.Dsa;

import java.util.*;

public class FindHashM {
    public static void main(String[] args) {

        int arr[] = {1,2,3,1,2,3,1,2};

        HashMap<Integer, Integer> freq = new HashMap<>();

        for(int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        HashMap<Integer, ArrayList<Integer>> sameFreq = new HashMap<>();

        for(int key : freq.keySet()) {

            int value = freq.get(key);

            if(!sameFreq.containsKey(value)) {
                sameFreq.put(value, new ArrayList<>());
            }

            sameFreq.get(value).add(key);
        }

       
        System.out.println("Numbers with same frequency:");

        for(int key : sameFreq.keySet()) {
            System.out.println("Frequency " + key + " → " + sameFreq.get(key));
        }
    }
}






















