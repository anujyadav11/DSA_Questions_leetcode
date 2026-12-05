/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Dota2 Senate using two queues and greedy circular-index simulation in O(n) time and O(n) space.
/* "I maintain two queues containing the indices of Radiant and Dire senators. In each round, I compare their earliest available indices. 
    The senator with the smaller index bans the opponent and gets scheduled for the next round by adding the senate length to their index. The remaining non-empty queue determines the winner." */

class Solution {
    public String predictPartyVictory(String senate) {
        int n = senate.length();
        Queue<Integer> radiant = new LinkedList<>();
        Queue<Integer> dire = new LinkedList<>();
        // Store the original indices of both parties.
        for (int i = 0; i < n; i++) {
            if (senate.charAt(i) == 'R') {
                radiant.offer(i);
            } else {
                dire.offer(i);
            }
        }
        // Simulate the voting process until one party is eliminated.
        while (!radiant.isEmpty() && !dire.isEmpty()) {
            int r = radiant.poll();
            int d = dire.poll();
            // The senator with the smaller index acts first.
            if (r < d) {
                // Radiant bans Dire and gets another turn next round.
                radiant.offer(r + n);
            } else {
                // Dire bans Radiant and gets another turn next round.
                dire.offer(d + n);
            }
        }
        // The party with remaining senators wins.
        return radiant.isEmpty() ? "Dire" : "Radiant";
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(n).
