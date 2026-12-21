/*********************************************** JAVA **************************************************/

// Optimal Solution - Add solution for Excel Sheet Column Title using base-26 conversion
/* "I solve this problem using a modified base-26 conversion. Since Excel column numbering starts from 1 instead of 0, I decrement the column number before calculating the remainder. 
    I convert the remainder into a character by adding it to 'A', append it to a StringBuilder, and divide the number by 26. Since the characters are generated from right to left, I reverse the final string." */

class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder sb = new StringBuilder();
        while (columnNumber > 0) {
            // Convert from 1-based indexing to 0-based indexing
            columnNumber--;
            // Get the current character position (0 to 25)
            int rem = columnNumber % 26;
            // Convert the remainder into its corresponding character
            sb.append((char) (rem + 'A'));
            // Move to the next position
            columnNumber = columnNumber / 26;
        }
        // Reverse because characters are generated from right to left
        return sb.reverse().toString();
    }
}

// Time Complexity :- O(log 26 N).
// Space Complexity :- O(log 26 N).
