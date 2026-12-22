/*********************************************** JAVA **************************************************/

// Optimal Solution - Solve LeetCode 1071 - Greatest Common Divisor of Strings using Euclidean algorithm
/* "I first check whether the two strings follow the same repeating pattern by comparing str1 + str2 with str2 + str1. 
    If they are different, no common divisor string exists. Otherwise, I calculate the GCD of their lengths using the Euclidean algorithm. 
    The prefix of the first string with that GCD length is the answer." */

class Solution {
    public String gcdOfStrings(String str1, String str2) {
        // Check whether both strings share the same repeating pattern
        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }
        // Find GCD of both string lengths
        int gcdLength = gcd(str1.length(), str2.length());
        // Return the common prefix of GCD length
        return str1.substring(0, gcdLength);
    }
    // Euclidean algorithm
    private int gcd(int a, int b) {
        return (b == 0) ? a : gcd(b, a % b);
    }
}

// Time Complexity :- O(n + m).
// Space Complexity :- O(n + m).
