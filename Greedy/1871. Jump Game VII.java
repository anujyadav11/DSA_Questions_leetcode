/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved Jump Game VII using BFS with farthest-index optimization to efficiently explore reachable positions in O(n) time.
/* The important lesson: Don't make a greedy jump when multiple future paths are possible. Explore all reachable positions and avoid revisiting already processed ranges. */

class Solution {
    public boolean canReach(String s, int minJump, int maxJump) {
        int n = s.length();
        // The destination must be reachable and contain '0'.
        if (s.charAt(n - 1) != '0') {
            return false;
        }
        boolean[] vis = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        q.offer(0);
        vis[0] = true;
        int farthest = 0;
        while (!q.isEmpty()) {
            int curr = q.poll();
            // Check every possible jump destination.
            int start = Math.max(curr + minJump, farthest + 1);
            int end = Math.min(curr + maxJump, n - 1);
            for (int next = start; next <= end; next++) {
                if (s.charAt(next) == '0') {
                    // Destination reached.
                    if (next == n - 1) {
                        return true;
                    }
                    vis[next] = true;
                    q.offer(next);
                }
            }
            // Avoid checking previously processed positions again.
            farthest = Math.max(farthest, end);
        }
        return vis[n - 1];
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(n).
