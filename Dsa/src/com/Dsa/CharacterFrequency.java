package com.Dsa;

import java.util.HashMap;

public class CharacterFrequency {
    public static void main(String[] args) {

        String str = "programming";

        HashMap<Character, Integer> freq = new HashMap<>();

        for(int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if(freq.containsKey(ch)) {
                freq.put(ch, freq.get(ch) + 1);
            } else {
                freq.put(ch, 1);
            }
        }

        System.out.println("Character Frequency:");

        for(char key : freq.keySet()) {
            System.out.println(key + " = " + freq.get(key));
        }
    }
}