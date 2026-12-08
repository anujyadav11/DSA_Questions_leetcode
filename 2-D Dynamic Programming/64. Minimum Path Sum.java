/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Minimum Path Sum using top-down dynamic programming and memoization with O(n × m) time complexity.
/* "I solved this using top-down dynamic programming with memoization. From each cell, I recursively calculate the minimum cost of reaching the destination through either the right or bottom direction. 
    I add the current cell's cost to the minimum of those two paths. Memoization ensures each cell is evaluated only once." */

class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        // Memoization table
        int[][] t = new int[n][m];
        for (int[] row : t) {
            Arrays.fill(row, -1);
        }
        return solve(grid, 0, 0, n, m, t);
    }
    public int solve(int[][] grid, int i, int j, int n, int m, int[][] t) {
        // Out of bounds: invalid path
        if (i >= n || j >= m) {
            return Integer.MAX_VALUE;
        }
        // Destination reached
        if (i == n - 1 && j == m - 1) {
            return grid[i][j];
        }
        // Return previously calculated result
        if (t[i][j] != -1) {
            return t[i][j];
        }
        // Explore down and right
        int down = solve(grid, i + 1, j, n, m, t);
        int right = solve(grid, i, j + 1, n, m, t);
        // Current cell cost + minimum of both paths
        return t[i][j] = grid[i][j] + Math.min(down, right);
    }
}


// Time Complexity :- O(n * m).
// Space Complexity :- O(n * m).

/*********************************************** JAVA **************************************************/

// Optimal Solution - Implemented Minimum Path Sum using bottom-up 2D dynamic programming with O(n × m) time complexity.
/* "I used bottom-up dynamic programming. I initialize the first row and column because they have only one possible path. 
    For every remaining cell, I take the minimum cost from its top and left neighbors and add the current cell's value. Finally, the bottom-right cell contains the minimum path sum." */

class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        // DP table to store minimum cost to reach each cell
        int[][] dp = new int[n][m];
        // Starting cell
        dp[0][0] = grid[0][0];
        // Initialize the first row (only possible direction: right)
        for (int col = 1; col < m; col++) {
            dp[0][col] = grid[0][col] + dp[0][col - 1];
        }
        // Initialize the first column (only possible direction: down)
        for (int row = 1; row < n; row++) {
            dp[row][0] = grid[row][0] + dp[row - 1][0];
        }
        // Fill the remaining DP table
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                // Minimum cost from top or left + current cell cost
                dp[i][j] = grid[i][j] + Math.min(dp[i - 1][j], dp[i][j - 1]);
            }
        }
        // Minimum cost to reach the destination
        return dp[n - 1][m - 1];
    }
}

// Time Complexity :- O(n * m).
// Space Complexity :- O(n * m).
