package knowing_what_to_track.valid_anagram;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * Given two strings, str1 and str2, check whether str2 is an anagram of str1.
 * An anagram is a word or phrase created by rearranging the letters
 * of another word or phrase while utilizing each of the original
 * letters exactly once.
 * */


/**
 *Pattern: Anagram
 * Length check
 * Frequency count using HashMap
 * Decrease count with second string
 * Map must be empty
 * Time complexity: O(n)
 * Space Complexity: O(k)
 */

public class ValidAnagram_Day0_260213 {

    public static void main(String[] args) {

        String str1 = "heart";
        String str2 = "earthh";

        String msg = """ 
        Is str2 %s an anagram of str1 %s ? %b
        """.formatted(str2, str1, isAnagram(str1, str2));

        System.out.println(msg);

    }

    private static boolean isAnagram(String str1, String str2){

        if(str1.length() != str2.length()) return false;

        Map<Character, Integer> mapCharFrequencies = new HashMap<>();

        for(Character c : str1.toCharArray()){
            int count = mapCharFrequencies.getOrDefault(c, 0);
            count = count + 1;
            mapCharFrequencies.put(c, count);
        }

        for(Character c : str2.toCharArray()){
            if(!mapCharFrequencies.containsKey(c)) return false;

            int count = mapCharFrequencies.get(c);
            count = count - 1;
            mapCharFrequencies.put(c, count);

            if(mapCharFrequencies.get(c) == 0){
                mapCharFrequencies.remove(c);
            }
        }

        return mapCharFrequencies.isEmpty();
    }
}
