package com.rajveer.week1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class StringAndArrayBasics {

    public static String reverseString(String input){
        StringBuilder op = new StringBuilder();

        for(int i=input.length()-1;i>=0;i--){
            op.append(input.charAt(i));
        }
        return op.toString();
    }

    public static boolean isPalindrome(String input){
        if(input == null ||input.isEmpty()){
            throw new IllegalArgumentException("Enter Correct input as Expected");
        }
        input = input.toLowerCase().replace(" ","");

        return input.equals(reverseString(input));
    }

    public static int[] findStats(int[] array){
        if(array == null || array.length < 2)
            throw new IllegalArgumentException("Enter Array Size must be 2 or greater");

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int sLargest = Integer.MIN_VALUE;

        for (int j : array) {
            if (j > max) {
                sLargest = max;
                max = j;
            } else if (j > sLargest && j!=max) {
                sLargest = j;
            }

            if (j < min) {
                min = j;
            }

        }
        if(sLargest == Integer.MIN_VALUE){
            throw new IllegalArgumentException("Enter Arrays that has Distinct Second largets value");
        }
        return new int[]{max,min,sLargest};
    }

    public static Map<String,Integer> countWordFrequency(String sentence){
        Map<String,Integer> map = new HashMap<>();


        if(sentence == null || sentence.isBlank()){
            throw new IllegalArgumentException("Enter Correct Sentence as Expected");
        }
        sentence = sentence.toLowerCase().trim();
        for(String s:sentence.split("\\s+")){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        return map;
    }

    public static void main(String[] args){
        System.out.println("String reverse Cases: ");

        System.out.println("Happy String: \"abcde\" to "+reverseString("abcde"));
//        System.out.println("Empty String: \"\" to "+reverseString(""));
//        System.out.println("Null String: \"null\" to "+reverseString(null));

        System.out.println("IsPalindrome Cases: ");
        System.out.println("Happy String: \"abcdedcba\" to "+isPalindrome("abcdedcba"));
//        System.out.println("False Palindrome String: \"abcde\" to "+isPalindrome(""));
//        System.out.println("Null String: \"null\" to "+isPalindrome(null));

        System.out.println("Array Stats Cases: ");
        System.out.println(Arrays.toString(findStats(new int[]{5,4,3})));
//        System.out.println(Arrays.toString(findStats(new int[]{5,5,5})));
//        System.out.println(Arrays.toString(findStats(new int[]{-5,-10,5})));
//        System.out.println(Arrays.toString(findStats(new int[]{})));
//        System.out.println(Arrays.toString(findStats(new int[]{5})));


        System.out.println(countWordFrequency("abcdeabcdefg bcscbackcsyghefi   nhsu sfsf fa fas fsa    asf asf a"));

    }
}
