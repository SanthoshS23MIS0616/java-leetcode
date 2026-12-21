class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Pick the first number
        for (int i = 0; i < nums.length; i++) {
            // Pick the second number after it
            for (int j = i + 1; j < nums.length; j++) {
                // Check if they add up to target
                if (nums[i] + nums[j] == target) {
                    return new int[] { i, j };
                }
            }
        }
        return new int[] {};
    }
}
