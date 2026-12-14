/*********************************************** JAVA **************************************************/

// Optimal Solution - Solved LeetCode 225 using a single queue with element rotation to implement LIFO stack operations.
/* "I implemented a stack using a single queue. After inserting a new element, I rotate all previously existing elements to the rear. 
    This ensures the newest element always remains at the front, allowing pop and top operations to execute in O(1) time." */

class MyStack {
    Queue<Integer> q;
    public MyStack() {
        // Initialize an empty queue.
        q = new LinkedList<>();
    }
    public void push(int x) {
        // Insert the new element at the rear.
        q.add(x);
        // Move all previous elements behind the newly inserted element.
        for (int i = 1; i < q.size(); i++) {
            q.add(q.remove());
        }
    }
    public int pop() {
        // Remove and return the front element (top of stack).
        return q.remove();
    }
    public int top() {
        // Return the front element without removing it.
        return q.peek();
    }
    public boolean empty() {
        // Check whether the queue is empty.
        return q.isEmpty();
    }
}

// Time Complexity :- O(n).
// Space Complexity :- O(1).
