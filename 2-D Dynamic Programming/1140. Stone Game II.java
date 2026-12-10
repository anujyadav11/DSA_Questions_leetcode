/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Stone Game II using 3D dynamic programming, memoization, and minimax strategy.
/* "I used top-down dynamic programming with memoization and a minimax strategy. The DP state tracks the current player, 
    the starting index, and the current M value. Alice maximizes her score, while Bob minimizes Alice's score. I memoize each state to avoid recalculating overlapping subproblems." */

class Solution {
    int n;
    // 3D memoization: t[person][i][M]
    int t[][][];
    public int stoneGameII(int[] piles) {
        n = piles.length;
        // Two players, n possible indices, and M up to n
        t = new int[2][101][101];
        // Initialize memoization table with -1
        for (int[][] layer : t) {
            for (int[] row : layer) {
                Arrays.fill(row, -1);
            }
        }
        // Alice starts (person = 1), index = 0, M = 1
        return solveForAlice(piles, 1, 0, 1);
    }
    public int solveForAlice(int[] piles, int person, int i, int M) {
        // All piles have been taken
        if (i >= n) return 0;
        // Return previously calculated result
        if (t[person][i][M] != -1)
            return t[person][i][M];
        // Alice maximizes her score; Bob minimizes Alice's score
        int res = (person == 1) ? 0 : Integer.MAX_VALUE;
        // Track the stones taken in the current move
        int stones = 0;
        // Current player can take between 1 and 2*M piles
        for (int x = 1; x <= Math.min(2 * M, n - i); x++) {
            // Add the next pile to the current selection
            stones += piles[i + x - 1];
            if (person == 1) {
                // Alice takes the piles and adds their stones
                // Bob gets the next turn
                res = Math.max(res,stones + solveForAlice(piles, 0, i + x, Math.max(M, x)));
            } else {
                // Bob takes the piles
                // Bob minimizes Alice's eventual score
                res = Math.min(res,solveForAlice(piles, 1, i + x, Math.max(M, x)));
            }
        }
        // Store and return the optimal result
        return t[person][i][M] = res;
    }
}

// Time Complexity :- O(n^3).
// Space Complexity :- O(n^2).
