/*********************************************** JAVA **************************************************/

// Optimal Solution - Solve LeetCode 67 Add Binary using two pointers and carry
/* "I simulate binary addition from right to left using two pointers. At each position, I add the available bits and the carry,
    append the result modulo 2, and calculate the next carry. Finally, I append any remaining carry and reverse the StringBuilder." */

class Solution {
    public String addBinary(String a, String b) {
        int n = a.length() - 1;
        int m = b.length() - 1;
        StringBuilder res = new StringBuilder();
        int sum = 0;
        int carry = 0;
        while (m >= 0 || n >= 0) {
            sum = carry;
            // Add digit from first binary string
            if (n >= 0) {
                sum += a.charAt(n) - '0';
                n--;
            }
            // Add digit from second binary string
            if (m >= 0) {
                sum += b.charAt(m) - '0';
                m--;
            }
            // Append the current binary digit
            res.append((sum % 2 == 0) ? '0' : '1');
            // Calculate carry
            carry = (sum > 1) ? 1 : 0;
        }
        // Append remaining carry
        if (carry == 1) {
            res.append('1');
        }
        return res.reverse().toString();
    }
}

// Time Complexity :- O(max(n, m)).
// Space Complexity :- O(max(n , m)).
