/*********************************************** JAVA **************************************************/

// Optimal Solution - Solve LeetCode 201 Bitwise AND of Numbers Range using bit manipulation
/* "I use Brian Kernighan's bit manipulation technique. While the right boundary is greater than the left boundary, 
    I remove the rightmost set bit from the right boundary using right & (right - 1). This eliminates bits that cannot be common across the entire range. 
    Once the boundaries meet or cross, their bitwise AND answers." */

class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        // Remove the rightmost set bit until left and right become equal
        while (left < right) {
            right = right & (right - 1);
        }
        // Return the common bitwise AND
        return left & right;
    }
}
// Time Complexity :- O(1).
// Space Complexity :- O(1).

class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        int shift = 0;
        // Find the common binary prefix
        while (left < right) {
            left = left >> 1;
            right = right >> 1;
            shift++;
        }
        // Restore the common prefix to its original position
        return left << shift;
    }
}

// Time Complexity :- O(W).
// Space Complexity :- O(1).
