import java.util.*;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        /* OPTION 1: Brute force -> O(n^2)
        * Iterate through nums -> loop i -> O(n)
        /* Iterate/check again one by one -> loop j -> O(n)
        * If nums[i] + nums[j] == target then return i, j
        * If not, return [] */
        
        /* OPTION 2: HashMap
        * target = num1 + num2
        * num1 = target - num2
        * num2 = target - num1
        * Iterate through nums
        * Calculate num2 = target - num1
        * Check in hashmap maps[diff]
        * If found, then return i, diffIndex
        * If not found, then insert to hashmap -> maps[nums[i]] = the index */
        
        int[] ans = new int[2];
        HashMap<Integer, Integer> maps = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (maps.get(diff) != null) {
                ans[0] = maps.get(diff);
                ans[1] = i;
                return ans;
            } else {
                maps.put(nums[i], i);
            }
        }
        
        return ans;
    }
}