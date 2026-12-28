/*********************************************** JAVA **************************************************/

// Optimal Solution - Solve Minimum Effort Path using modified Dijkstra's algorithm, Min Heap, and minimax path relaxation.
/* "I approach this problem using Dijkstra's algorithm with a min heap. Unlike standard shortest-path Dijkstra, where we minimize the sum of edge weights, here we minimize the maximum height difference encountered along a path.
    I maintain a result matrix that stores the minimum effort required to reach each cell. Starting from the top-left cell with effort zero, I explore its four neighbors. For every neighbor, I calculate the new effort using the maximum of the current path effort and the height difference between the two cells.
    If this effort improves the previously stored value, I update the result matrix and push the neighbor into the min heap.
    Since the min heap always processes the smallest effort first, we can return as soon as the destination is removed from the heap." */

class Solution {
    // Four possible movement directions: up, down, left, right
    private final int[][] dirs = {{-1, 0},{1, 0},{0, -1},{0, 1}};
    public int minimumEffortPath(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;
        // Stores the minimum effort required to reach each cell
        int[][] result = new int[m][n];
        // Initially, all cells are unreachable
        for (int[] row : result) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        // Min Heap: {effort, row, column}
        // Always processes the cell with the minimum effort first
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        // Starting cell has an effort of 0
        pq.offer(new int[]{0, 0, 0});
        result[0][0] = 0;
        while (!pq.isEmpty()) {
            // Extract the cell with the minimum current effort
            int[] curr = pq.poll();
            int diff = curr[0];
            int x = curr[1];
            int y = curr[2];
            // Skip outdated entries
            if (diff > result[x][y]) {
                continue;
            }
            // Destination reached with minimum possible effort
            if (x == m - 1 && y == n - 1) {
                return diff;
            }
            // Explore all four neighboring cells
            for (int[] dir : dirs) {
                int nx = x + dir[0];
                int ny = y + dir[1];
                // Check whether the neighboring cell is inside the grid
                if (nx >= 0 && nx < m && ny >= 0 && ny < n) {
                    // Calculate the effort required to move to the neighbor
                    int newDiff = Math.max(diff,Math.abs(heights[x][y] - heights[nx][ny]));
                    // Update only if we found a better path
                    if (newDiff < result[nx][ny]) {
                        result[nx][ny] = newDiff;
                        // Add the updated cell to the Min Heap
                        pq.offer(new int[]{newDiff, nx, ny});
                    }
                }
            }
        }
        return result[m - 1][n - 1];
    }
}

// Time Complexity :- O(m * n *log(m * n)).
// Space Complexity :- O(m * n).
