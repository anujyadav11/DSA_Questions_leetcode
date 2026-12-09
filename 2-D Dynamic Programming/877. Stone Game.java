/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Stone Game using interval DP, memoization, and minimax strategy in O(n²) time and space.
/* "I used interval dynamic programming with memoization. For each interval, I calculate the maximum score Alice can secure by choosing either endpoint. 
    Since Bob plays optimally, I take the minimum of Alice's possible future scores after Bob's response. Alice then chooses the option that maximizes her total score." */

class Solution {
    int n;
    // Memoization table to store maximum score for each interval
    int[][] t = new int[501][501];
    public boolean stoneGame(int[] piles) {
        n = piles.length;
        // Calculate total sum of all piles
        int sum = 0;
        for (int num : piles) {
            sum += num;
        }
        // Initialize memoization table
        for (int[] row : t) {
            Arrays.fill(row, -1);
        }
        // Calculate Alice's maximum possible score
        int alice_Score = solve(piles, 0, n - 1);
        // Alice wins if her score is greater than half the total
        return alice_Score > sum / 2;
    }
    public int solve(int[] piles, int i, int j) {
        // No piles remaining
        if (i > j)
            return 0;
        // Return previously calculated result
        if (t[i][j] != -1)
            return t[i][j];
        // Alice takes the rightmost pile
        // Bob then chooses the move that minimizes Alice's future score
        int take_j = piles[j] + Math.min(solve(piles, i, j - 2),solve(piles, i + 1, j - 1));
        // Alice takes the leftmost pile
        // Bob then chooses the move that minimizes Alice's future score
        int take_i = piles[i] + Math.min(solve(piles, i + 2, j),solve(piles, i + 1, j - 1));
        // Alice chooses the option giving her the maximum score
        return t[i][j] = Math.max(take_i, take_j);
    }
}

// Time Complexity :- O(n^2).
// Space Complexity :- O(n^2).
