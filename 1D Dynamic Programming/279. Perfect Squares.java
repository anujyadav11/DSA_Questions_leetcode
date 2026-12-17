/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved LeetCode 279 using Top-Down Memoization and Bottom-Up Tabulation to calculate the minimum number of perfect squares.
/* Top-Down: "I use recursion to explore every possible perfect square and memoize the minimum number of squares required for each remaining value."
    Bottom-Up: "I build a DP array from zero to n, considering every perfect square that can contribute to the current number and taking the minimum number of squares." */

class Solution {
    // Memoization array: stores minimum squares needed for each n.
    int[] t = new int[10001];
    public int helper(int n) {
        // Base case: zero requires zero perfect squares.
        if (n == 0) return 0;
        // Return the previously calculated result.
        if (t[n] != -1) {
            return t[n];
        }
        int minCount = Integer.MAX_VALUE;
        // Try every possible perfect square <= n.
        for (int i = 1; i * i <= n; i++) {
            // Take ne square and solve the remaining subproblem.
            int res = 1 + helper(n - i * i);
            // Keep the minimum number of squares.
            minCount = Math.min(res, minCount);
        }
        // Store the result before returning.
        return t[n] = minCount;
    }
    public int numSquares(int n) {
        // -1 indicates that a state has not been calculated.
        Arrays.fill(t, -1);
        return helper(n);
    }
}

class Solution {
    public int numSquares(int n) {
        // dp[i] stores the minimum perfect squares needed to make i.
        int dp[] = new int[n + 1];
        // Initialize all states with a large value.
        Arrays.fill(dp, n + 1);
        // Base case: zero requires zero squares.
        dp[0] = 0;
        // Calculate the answer for every number from 1 to n.
        for (int i = 1; i <= n; i++) {
            // Consider using 1^2 as one of the squares.
            dp[i] = 1 + dp[i - 1];
            // Try all other perfect squares <= i.
            for (int j = 2; j * j <= i; j++) {
                // Take j*j and solve the remaining amount.
                dp[i] = Math.min(dp[i], 1 + dp[i - j * j]);
            }
        }
        return dp[n];
    }
}


// Time Complexity :- O(n under root n).
// Space Complexity :- O(n).
