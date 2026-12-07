/*********************************************** JAVA **************************************************/

// Optimal Solution - Implemented Unique Paths II using recursive dynamic programming with memoization to efficiently count paths while avoiding obstacles.
/* "I used top-down dynamic programming with memoization. At each cell, I calculate the number of paths by adding the paths from the right and bottom cells. 
    Obstacles and out-of-bound positions contribute zero, while reaching the destination contributes one. Memoization ensures each cell is computed only once." */

class Solution {
    int n, m;
    // Memoization table: stores the number of unique paths from (i, j)
    int[][] t = new int[101][101];
    public int solve(int[][] grid, int i, int j) {
        // Out of bounds or obstacle encountered
        if (i >= m || j >= n || grid[i][j] == 1) {
            return 0;
        }
        // Destination reached
        if (i == m - 1 && j == n - 1)
            return 1;
        // Return previously computed result
        if (t[i][j] != -1)
            return t[i][j];
        // Explore possible directions
        int right = solve(grid, i + 1, j);
        int down = solve(grid, i, j + 1);
        // Store and return total paths
        return t[i][j] = right + down;
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        m = obstacleGrid.length;
        n = obstacleGrid[0].length;
        // Initialize memoization table with -1
        for (int[] row : t) {
            Arrays.fill(row, -1);
        }
        return solve(obstacleGrid, 0, 0);
    }
}

// Time Complexity :- O(m * n).
// Space Complexity :- O(m * n).
