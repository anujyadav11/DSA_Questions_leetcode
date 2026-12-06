/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Subarray Sum Equals K using prefix sums and HashMap frequency counting in O(n) average time and O(n) space.
/* "I maintain a running prefix sum and store the frequency of previously encountered prefix sums in a HashMap. 
    For every element, I check whether prefixSum - k exists. Its frequency tells me how many subarrays ending at the current index have sum k." */

class Solution {
    public int subarraySum(int[] nums, int k) {
        // Store prefix sums and their frequencies.
        Map<Integer, Integer> sumCountMap = new HashMap<>();
        // An initial prefix sum of 0 occurs once.
        // This handles subarrays starting from index 0.
        sumCountMap.put(0, 1);
        int res = 0;
        int prefixSum = 0;
        for (int num : nums) {
            // Calculate the running prefix sum.
            prefixSum += num;
            // If prefixSum - k exists, the difference represents
            // a previous prefix sum that forms a subarray with sum k.
            if (sumCountMap.containsKey(prefixSum - k)) {
                res += sumCountMap.get(prefixSum - k);
            }
            // Store or update the frequency of the current prefix sum.
            sumCountMap.put(
                prefixSum,
                sumCountMap.getOrDefault(prefixSum, 0) + 1
            );
        }
        return res;
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(n).
