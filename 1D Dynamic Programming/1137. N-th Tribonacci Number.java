/*********************************************** JAVA **************************************************/

// Optimal Solution - Implemented iterative bottom-up dynamic programming with three rolling variables, achieving O(n) time and O(1) auxiliary space.
/* "I use bottom-up dynamic programming to calculate the Tribonacci number. Since each number depends only on the previous three numbers, I maintain three variables instead of an entire DP array. 
    I iteratively calculate the next value and shift the variables forward until I reach n." */

class Solution {
    public int tribonacci(int n) {
        // Base cases:
        // T(0) = 0, T(1) = 1, T(2) = 1.
        if (n <= 2) {
            return (n == 0) ? 0 : 1;
        }
        // Store the previous three Tribonacci numbers.
        int prev0 = 0;  // T(i - 3)
        int prev1 = 1;  // T(i - 2)
        int prev2 = 1;  // T(i - 1)
        // Stores the current Tribonacci number.
        int sum = 0;
        // Calculate Tribonacci numbers starting from T(3).
        for (int i = 3; i <= n; i++) {
            // Current number = sum of the previous three numbers.
            sum = prev0 + prev1 + prev2;
            // Shift the previous three values forward.
            prev0 = prev1;
            prev1 = prev2;
            prev2 = sum;
        }
        // Return the N-th Tribonacci number.
        return sum;
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(1).
