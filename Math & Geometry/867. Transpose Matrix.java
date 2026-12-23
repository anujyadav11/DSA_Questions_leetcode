/*********************************************** JAVA **************************************************/

// Optimal Solution - Transpose a matrix by swapping row and column indices using 2D array traversal.
/* "I solve this using a matrix traversal approach. First, I calculate the original matrix dimensions and create a new matrix with swapped dimensions. 
    Then I traverse the original matrix using nested loops and place each element at the corresponding reversed index in the result matrix, meaning res[j][i] = matrix[i][j]. 
    Finally, I return the transposed matrix. This takes O(n × m) time and O(n × m) space for the output." */

class Solution {
    public int[][] transpose(int[][] matrix) {
        // Get the number of rows in the original matrix
        int n = matrix.length;
        // Get the number of columns in the original matrix
        int m = matrix[0].length;
        // Create a result matrix with swapped dimensions
        // Original: n x m
        // Transposed: m x n
        int res[][] = new int[m][n];
        // Traverse every element of the original matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                // Swap row and column positions
                // Original matrix[i][j] becomes res[j][i]
                res[j][i] = matrix[i][j];
            }
        }
        // Return the transposed matrix
        return res;
    }
}

// Time Complexity :- O(n * m).
// Space Complexity :- O(n * m).
