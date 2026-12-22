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
        if(input.equals(reverseString(input))){
            return true;
        }
        return false;
    }

    public static int[] findStats(int[] array){
        int [] ans = new int[3];

        if(array.length < 2 ) return new int[]{0,0,0};

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int sLargest = Integer.MIN_VALUE;

        for (int j : array) {
            if (j > max) {
                sLargest = max;
                max = j;
            } else if (j > sLargest) {
                sLargest = j;
            }

            if (j < min) {
                min = j;
            }

        }
        return new int[]{max,min,sLargest};
    }

    public static Map<Character,Integer> countWordFrequency(String sentence){
        Map<Character,Integer> map = new HashMap<>();

        for(char c:sentence.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        return map;
    }

    public static void main(String[] args){
        String reversesString = reverseString("abcde");
        System.out.println(reversesString);

        boolean isReverseEqual = isPalindrome("abcdcba");
        System.out.println(isReverseEqual);

        System.out.println(Arrays.toString(findStats(new int[]{-10,-2,-3,1})));

        System.out.println(countWordFrequency("abcdeabcdefg bcscbackcsyghefi"));

    }
}
