/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Longest Turbulent Subarray using space-optimized dynamic programming with two states for alternating comparisons.
/* "I maintain two DP states representing turbulent subarrays ending at the current index with an increasing or decreasing final comparison. 
    Each direction extends only the opposite direction, while equal elements reset both states." */

class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int inc = 1, dec = 1, res = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                // Current pair is decreasing.
                // Extend the previous increasing sequence.
                dec = inc + 1;
                inc = 1;
            } else if (arr[i] > arr[i - 1]) {
                // Current pair is increasing.
                // Extend the previous decreasing sequence.
                inc = dec + 1;
                dec = 1;
            } else {
                // Equal adjacent elements break the turbulent sequence.
                inc = 1;
                dec = 1;
            }
            // Update the maximum turbulent subarray length.
            res = Math.max(res, Math.max(inc, dec));
        }
        return res;
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(1).
