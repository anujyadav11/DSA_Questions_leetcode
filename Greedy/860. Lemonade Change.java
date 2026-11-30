/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Lemonade Change using a greedy approach, tracking $5 and $10 bill counts to provide change efficiently.
/* "I maintain counts of $5 and $10 bills and use a greedy strategy to preserve smaller denominations. For a $20 payment, I prioritize using a $10 and a $5 to save smaller bills for future transactions." */

class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five = 0, ten = 0;
        for (int i : bills) {
            if (i == 5) {
                // Customer pays exactly $5. No change needed.
                five++;
            } else if (i == 10) {
                // Customer pays $10. Return one $5 as change.
                five--;
                ten++;
            } else if (ten > 0) {
                // Customer pays $20. Prefer giving $10 + $5.
                five--;
                ten--;
            } else {
                // No $10 available, so give three $5 bills.
                five -= 3;
            }
            // If we don't have enough $5 bills, change cannot be given.
            if (five < 0) return false;
        }
        return true;
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(1).
