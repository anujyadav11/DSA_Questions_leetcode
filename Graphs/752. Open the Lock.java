/*********************************************** JAVA **************************************************/

// Optimal Solution - Solve Open the Lock using BFS, level-order traversal, and HashSet-based deadend and visited tracking.
/* "I model every four-digit lock combination as a graph node. Each node has up to eight neighbors because every wheel can rotate in two directions. 
    I use BFS because every rotation has an equal cost, so the first time I reach the target, I have found the shortest path. 
    I maintain a HashSet containing deadends and visited combinations to prevent invalid states and repeated processing. I process the queue level by level, 
    where each level represents one additional rotation." */

class Solution {
    // Generate all 8 possible neighboring combinations
    // by rotating each of the 4 wheels forward and backward
    void fillNeighbors(Queue<String> que, String curr, Set<String> st) {
        // String is immutable, so use StringBuilder to modify characters
        StringBuilder sb = new StringBuilder(curr);
        // Each lock has 4 wheels
        for (int i = 0; i < 4; i++) {
            // Store the original character
            char ch = sb.charAt(i);
            // Rotate backward: 0 wraps around to 9
            char dec = ch == '0' ? '9' : (char)(ch - 1);
            // Rotate forward: 9 wraps around to 0
            char inc = ch == '9' ? '0' : (char)(ch + 1);
            // Try decrementing the current wheel
            sb.setCharAt(i, dec);
            String next = sb.toString();
            // Add only if it is neither a deadend nor previously visited
            if (st.add(next)) {
                que.offer(next);
            }
            // Try incrementing the current wheel
            sb.setCharAt(i, inc);
            next = sb.toString();
            // Add only if it is neither a deadend nor previously visited
            if (st.add(next)) {
                que.offer(next);
            }
            // Restore the original character before moving to next wheel
            sb.setCharAt(i, ch);
        }
    }
    public int openLock(String[] deadends, String target) {
        // Store deadends in a HashSet for O(1) average lookup
        Set<String> st = new HashSet<>(Arrays.asList(deadends));
        String start = "0000";
        // If starting combination is blocked, reaching target is impossible
        if (st.contains(start)) {
            return -1;
        }
        // BFS queue stores lock combinations
        Queue<String> que = new LinkedList<>();
        // Start BFS from 0000
        que.offer(start);
        // Mark starting combination as visited
        st.add(start);
        // Number of moves required
        int level = 0;
        while (!que.isEmpty()) {
            // Process all combinations at the current BFS level
            int n = que.size();
            while (n-- > 0) {
                // Get the current lock combination
                String curr = que.poll();
                // If target is reached, return minimum moves
                if (curr.equals(target)) {
                    return level;
                }
                // Generate all possible neighboring combinations
                fillNeighbors(que, curr, st);
            }
            // Move to the next BFS level
            level++;
        }
        // Target cannot be reached
        return -1;
    }
}

// Time Complexity :- O(10^4 * 4).
// Space Complexity :- O(10^4).
