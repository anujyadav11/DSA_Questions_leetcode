/*********************************************** JAVA **************************************************/

// Optimal Solution - Insert GCD nodes between adjacent linked-list elements using recursion and the Euclidean algorithm.
/* "I solve this using recursion and linked-list manipulation. First, I recursively process the remaining linked list until I reach the last node. 
    While returning from recursion, I calculate the GCD of the current node and its original next node using the Euclidean algorithm. 
    I create a new node containing that GCD and insert it between the current node and the processed list. This way, every original adjacent pair gets exactly one GCD node inserted between them." */

class Solution {
    // Calculate GCD using the Euclidean algorithm
    private int gcd(int a, int b) {
        // Base case: when b becomes 0, a is the GCD
        if (b == 0)
            return a;
        // Recursively calculate GCD using remainder
        return gcd(b, a % b);
    }
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        // Base case: no node or only one node
        // No pair exists between which we can insert a GCD node
        if (head == null || head.next == null)
            return head;
        // Recursively process the remaining linked list
        ListNode temp = insertGreatestCommonDivisors(head.next);
        // Calculate GCD of the current node and its original next node
        ListNode gcdNode = new ListNode(gcd(head.val, head.next.val));
        // Connect the newly created GCD node to the processed list
        gcdNode.next = temp;
        // Insert the GCD node immediately after the current node
        head.next = gcdNode;
        // Return the current node as the head of the processed list
        return head;
    }
}

// Time Complexity :- O(n * log v).
// Space Complexity :- O(n).
