/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Maximum Sum Circular Subarray using dual Kadane's algorithms to calculate maximum and minimum subarray sums in linear time.
/* "I calculate both the maximum and minimum subarray sums using Kadane's algorithm. The maximum circular sum is the total array sum minus the minimum subarray sum. 
    I also handle the all-negative case separately to avoid returning zero from an empty subarray." */

 class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n = nums.length;
        // Calculate the total sum of the array.
        int totalSum = Arrays.stream(nums).sum();
        // Find minimum and maximum subarray sums using Kadane's algorithm.
        int minSum = kadaneMin(nums, n);
        int maxSum = kadaneMax(nums, n);
        // Maximum circular sum = total sum - minimum subarray sum.
        int circularSum = totalSum - minSum;
        // If all elements are negative, avoid selecting an empty subarray.
        if (maxSum > 0) {
            return Math.max(maxSum, circularSum);
        }
        return maxSum;
    }
    // Standard Kadane's algorithm to find maximum subarray sum.
    int kadaneMax(int[] nums, int n) {
        int sum = nums[0];
        int maxSum = nums[0];
        for (int i = 1; i < n; i++) {
            sum = Math.max(sum + nums[i], nums[i]);
            maxSum = Math.max(maxSum, sum);
        }
        return maxSum;
    }
    // Modified Kadane's algorithm to find minimum subarray sum.
    int kadaneMin(int[] nums, int n) {
        int sum = nums[0];
        int minSum = nums[0];
        for (int i = 1; i < n; i++) {
            sum = Math.min(sum + nums[i], nums[i]);
            minSum = Math.min(minSum, sum);
        }
        return minSum;
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(1).̨
