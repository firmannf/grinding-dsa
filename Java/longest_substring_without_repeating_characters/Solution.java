import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        /**
         * Naive approach: Check one by one
         */

        /**
         * Better approach: Variable length sliding window
         * Loop until the end of the char
         * Use hashmap for O(1) operations and checking duplicate char
         * Start from the left, move the pointer one by one with rules
         *  - Put into hashmap
         *  - Add max_char++
         *  - If there is duplicate then move the start pointer until there is no duplicate char anymore 
         */
        int start = 0;
        HashMap<Character, Integer> state = new HashMap<>();
        int maxChar = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            state.put(ch, state.getOrDefault(ch, 0) + 1);

            while (state.get(ch) > 1) {
                char startChar = s.charAt(start);
                state.put(startChar, state.getOrDefault(startChar, 0) - 1);
                start++;
            }

            maxChar = Math.max(maxChar, i - start + 1);
        }

        return maxChar;
    }
}