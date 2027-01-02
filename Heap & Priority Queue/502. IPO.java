/*********************************************** JAVA **************************************************/

// Optimal Solution - Maximised IPO capital using a greedy sorting and max-heap strategy, efficiently selecting the highest-profit project among all currently affordable projects.
/* "I first store each project as a pair of required capital and profit, then sort all projects by required capital. 
    I maintain a pointer to track projects that haven't yet been considered and a max heap containing profits of all currently affordable projects. 
    At each iteration, I add newly affordable projects to the heap, select the highest-profit one, and update my capital. I repeat this at most k times." */

class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        // Store each project as [required capital, profit].
        int[][] projects = new int[n][2];
        for (int i = 0; i < n; i++) {
            projects[i][0] = capital[i];
            projects[i][1] = profits[i];
        }
        // Sort projects by required capital in ascending order.
        Arrays.sort(projects, (a, b) -> Integer.compare(a[0], b[0]));
        // Max heap: highest profit among affordable projects comes first.
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        // Pointer to track projects not yet considered.
        int i = 0;
        // Select at most k projects.
        while (k-- > 0) {
            // Add every currently affordable project to the max heap.
            while (i < n && projects[i][0] <= w) {
                pq.offer(projects[i++][1]);
            }
            // No affordable project is available.
            if (pq.isEmpty()) {
                break;
            }
            // Select the affordable project with maximum profit.
            w += pq.poll();
        }
        // Return maximized capital.
        return w;
    }
}

// Time Complexity :- O(n log n + k log k).
// Space Complexity :- O(n).
