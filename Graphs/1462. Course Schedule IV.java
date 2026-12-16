/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved LeetCode 1462 using Floyd–Warshall transitive closure to efficiently answer course prerequisite queries.
/* "I used Floyd–Warshall to compute the transitive closure of the prerequisite graph. Initially, I marked all direct prerequisite relationships in a boolean matrix. 
    Then I considered every course as an intermediate vertex and updated the matrix to capture indirect relationships. Finally, each query could be answered in O(1)." */

class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        // mat[s][d] indicates whether course s is a prerequisite of d.
        boolean mat[][] = new boolean[numCourses][numCourses];
        // Build the initial prerequisite relationships.
        for (int i = 0; i < prerequisites.length; i++) {
            int s = prerequisites[i][0];
            int d = prerequisites[i][1];
            mat[s][d] = true;
        }
        // Floyd-Warshall: find indirect prerequisite relationships.
        for (int k = 0; k < numCourses; k++) {
            for (int s = 0; s < numCourses; s++) {
                for (int d = 0; d < numCourses; d++) {
                    // s is a prerequisite of d if:
                    // s directly reaches d OR
                    // s reaches k AND k reaches d.
                    mat[s][d] = mat[s][d] || (mat[s][k] && mat[k][d]);
                }
            }
        }
        // Answer each prerequisite query.
        List<Boolean> ans = new ArrayList<>();
        for (int i = 0; i < queries.length; i++) {
            int s = queries[i][0];
            int d = queries[i][1];
            ans.add(mat[s][d]);
        }
        return ans;
    }
}


// Time Complexity :- O(V^3 + E + Q).
// Space Complexity :- O(V^2).
