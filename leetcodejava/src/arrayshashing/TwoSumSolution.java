package arrayshashing;

import java.util.Map;

// Problem: Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
// You may assume that each input would have exactly one solution, and you may not use the same element twice.
// You can return the answer in any order.
public class TwoSumSolution {
    public int[] twoSum(int[] nums, int target) {
        //Goal: Find two indices in an array where the values sum to a target number.
    // 1. Understand: We need to find two indices such that nums[i] + nums[j] == target.
        // 2. Match: We use a HashMap to store (Value -> Index) for O(1) lookups.
        Map<Integer, Integer> map = new java.util.HashMap<>();
        // 3. Plan: Iterate through the array once.
        for(int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if(map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }
            map.put(nums[i], i);
        }

       // 4. Implement: Return empty array if no solution found.
        return new int[] {};
    }
}   
