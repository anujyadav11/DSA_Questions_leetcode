/*********************************************** JAVA **************************************************/

// Optimal Solution - Convert Roman numerals to integers using HashMap lookup and conditional subtraction in a single traversal.
/* "I use a HashMap to map each Roman numeral character to its integer value. Then I traverse the string once. If the current character has a greater value than the previous character, it indicates subtractive notation. 
    Since the previous value was already added, I subtract twice its value while adding the current value. Otherwise, I simply add the current value. This gives an O(n) time solution with O(1) auxiliary space." */

class Solution {
    public int romanToInt(String s) {
        // Create a HashMap to store Roman symbols and their integer values
        HashMap<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);
        // Store the final integer result
        int res = 0;
        // Traverse each character of the Roman numeral
        for (int i = 0; i < s.length(); i++) {
            // If the current value is greater than the previous value,
            // apply the subtractive notation rule
            if (i > 0 && map.get(s.charAt(i)) > map.get(s.charAt(i - 1))) {
                // Subtract twice the previous value:
                // it was already added in the previous iteration,
                // so subtracting twice corrects the earlier addition
                res += map.get(s.charAt(i)) - 2 * map.get(s.charAt(i - 1));
            } else {
                // Otherwise, simply add the current Roman symbol's value
                res += map.get(s.charAt(i));
            }
        }
        // Return the converted integer
        return res;
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(1).
