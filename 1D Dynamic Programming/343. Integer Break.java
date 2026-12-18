/*********************************************** JAVA **************************************************/

// Optimal Solution - Solve LeetCode 343 Integer Break using top-down DP with memoization
/* "I used top-down dynamic programming with memoization. For each number, I tried every possible first split. 
    I considered both keeping the remaining part intact and breaking it recursively. I stored the maximum product for each state to avoid repeated calculations." */
  
class Solution {
    int t[] = new int[59];
    public int solve(int n) {
        // Base case: only one way to break 1
        if (n == 1)
            return 1;
        // Return previously calculated result
        if (t[n] != -1) {
            return t[n];
        }
        int res = Integer.MIN_VALUE;
        // Try every possible first split
        for (int i = 1; i <= n - 1; i++) {
            // Either keep (n-i) as one number or break it further
            int prod = i * Math.max(n - i, solve(n - i));
            res = Math.max(res, prod);
        }
        // Store and return the maximum product
        return t[n] = res;
    }
    public int integerBreak(int n) {
        Arrays.fill(t, -1);
        return solve(n);
    }
}

// Time Complexity :- O(n^2).
// Space Complexity :- O(n).
