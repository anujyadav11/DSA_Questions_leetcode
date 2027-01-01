/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved First Missing Positive using in-place index-based marking to achieve O(n) time and O(1) auxiliary space.
/* "I use the fact that for an array of size n, the first missing positive must lie between 1 and n+1. First, I replace all numbers outside the range [1, n] with n+1. 
    Then I use index-based marking: for every valid number x, I mark index x-1 as negative to indicate that x exists. Finally, I traverse the array and return the first index that remains positive, 
    plus one. If every index is negative, I return n+1. This gives O(n) time and O(1) auxiliary space." */

class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        // Step 1: Replace all numbers outside the range [1, n]
        // with n + 1 because they cannot affect the answer.
        for (int i = 0; i < n; i++) {
            if (nums[i] <= 0 || nums[i] > n) {
                nums[i] = n + 1;
            }
        }
        // Step 2: Mark the presence of each number.
        // Number x is represented by index x - 1.
        for (int i = 0; i < n; i++) {
            int num = Math.abs(nums[i]);
            // Ignore numbers outside the valid range.
            if (num > n) continue;
            // Mark the corresponding index as negative.
            if (nums[num - 1] > 0) {
                nums[num - 1] = -nums[num - 1];
            }
        }
        // Step 3: Find the first positive index.
        // Its corresponding number is missing.
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }
        // All numbers from 1 to n are present.
        return n + 1;
    }
}

// Time Complexity :- O(3n).
// Space Complexity :- O(1).
