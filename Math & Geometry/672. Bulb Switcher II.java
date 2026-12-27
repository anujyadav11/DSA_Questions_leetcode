/*********************************************** JAVA **************************************************/

// Optimal Solution - Solve Bulb Switcher II using mathematical state reduction and constant-time configuration counting.
/* "The problem appears to require simulating multiple button presses, but each button is an involution: pressing it twice cancels its effect. Therefore, only the parity of each button's press count matters. 
    By analyzing the possible configurations for different bulb counts and press limits, we can derive a constant-time solution. The answer is bounded by eight configurations for three or more bulbs." */

 class Solution {
    public int flipLights(int n, int m) {
        // If no button presses are allowed or there are no bulbs,
        // the initial configuration is the only possible state
        if (m == 0 || n == 0) return 1;
        // With one bulb, it can only be ON or OFF
        if (n == 1) return 2;
        // With two bulbs:
        // One press produces 3 possible configurations
        // Two or more presses produce all 4 configurations
        if (n == 2) return m == 1 ? 3 : 4;
        // For 3 or more bulbs:
        // One press produces 4 possible configurations
        if (m == 1) return 4;
        // Two presses produce 7 configurations
        // Three or more presses produce all 8 possible configurations
        return m == 2 ? 7 : 8;
    }
}

// Time Complexity :- O(1).
// Space Complexity :- O().
