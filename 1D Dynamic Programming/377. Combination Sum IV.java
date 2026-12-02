/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Combination Sum IV using top-down dynamic programming and memoization to count ordered combinations efficiently.
/* "I use top-down dynamic programming. At every state, I try every available number and recursively solve the remaining target. 
    Since order matters, each recursive call starts from index zero. Memoization prevents recalculating the same target state." */

class Solution {
    int n;
    int t[][] = new int[201][1001];
    public int solve(int idx, int[] nums, int target) {
        // If target becomes negative, this combination is invalid.
        if (target < 0) {
            return 0;
        }
        // Found a valid combination.
        if (target == 0) {
            return 1;
        }
        if (idx >= n) {
            return 0;
        }
        // Return the previously calculated result.
        if (t[idx][target] != -1)
            return t[idx][target];
        int res = 0;
        // Try every number because order matters in Combination Sum IV.
        for (int i = idx; i < n; i++) {
            int take = solve(0, nums, target - nums[i]);
            res += take;
        }
        return t[idx][target] = res;
    }
    public int combinationSum4(int[] nums, int target) {
        n = nums.length;
        // Initialize memoization table with -1.
        for (int[] row : t) {
            Arrays.fill(row, -1);
        }
        return solve(0, nums, target);
    }
}

// Time Complexity :- O(n * T).
// Space Complexity :- O(n * T).
