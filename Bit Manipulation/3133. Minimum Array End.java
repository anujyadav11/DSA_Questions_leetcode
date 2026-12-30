/*********************************************** JAVA **************************************************/

// Optimal Solution - Implemented an iterative bitwise OR approach to generate increasing numbers while preserving the set bits of the given integer.
/* "I initialize the result with x and iteratively generate the next number by incrementing the current value and applying bitwise OR with x. 
    This ensures that every generated number retains the set bits of x." */

class Solution {
    public long minEnd(int n, int x) {
        // Initialize num with x because the first element
        // of the array must contain all set bits of x.
        long num = x;
        // Generate the remaining n - 1 elements.
        for (int i = 1; i < n; i++) {
            // Increment num to get a larger value.
            // Perform bitwise OR with x to ensure that
            // all set bits present in x remain set.
            num = (num + 1) | x;
        }
        // Return the final element of the array.
        return num;
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(1).
