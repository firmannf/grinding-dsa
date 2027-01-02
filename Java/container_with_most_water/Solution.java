import java.util.*;

class Solution {
    public int maxArea(int[] height) {
       /**
        * Naive approach: Nested loop
        */ 

        /**
        * Better approach: Two pointer
        * The first element as left pointer and the last element as right pointer
        * The width that should be checked is n - 1
        * The hight that should be counted is the lowest one because water overflow can happen
        * If height[left] < height[right], move left pointer one position to the right
        * Otherwise, move right pointer one position to the left
        * If condition met and new max area bigger than previous max area, set as new max area
        * Iterate as long as left pointer lower than right pointer
        */ 
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;

        while (left < right) {
            int minHeight = Math.min(height[left], height[right]);
            int width = right - left;
            int area = minHeight * width;
            maxArea = Math.max(area, maxArea);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }
}