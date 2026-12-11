/*********************************************** JAVA **************************************************/

// Optimal Solution - Implemented a custom HashSet in Java using hashing and separate chaining with linked lists for collision handling, supporting add, remove, and lookup operations in O(1) average time.
/* "I implemented a custom HashSet in Java using hashing and separate chaining. I used an array of linked lists to manage buckets and a modulo-based hash function to determine the bucket index. 
    Collisions are handled by storing multiple elements in the same linked list. I also ensure duplicate elements are not inserted and support efficient add, remove, and contains operations." */

class MyHashSet {
    // Total number of buckets
    private int numBuckets;
    // Each bucket stores a linked list to handle collisions
    private List<Integer>[] buckets;
    // Initialize the HashSet
    @SuppressWarnings("unchecked")
    public MyHashSet() {
        numBuckets = 15000;
        buckets = new LinkedList[numBuckets];
        // Initialize every bucket with an empty linked list
        for (int i = 0; i < numBuckets; i++) {
            buckets[i] = new LinkedList<>();
        }
    }
    // Hash function to determine the bucket index
    private int getHashValue(int key) {
        return key % numBuckets;
    }
    // Insert a key if it doesn't already exist
    public void add(int key) {
        int index = getHashValue(key);
        if (!buckets[index].contains(key)) {
            buckets[index].add(key);
        }
    }
    // Remove a key if it exists
    public void remove(int key) {
        int index = getHashValue(key);
        buckets[index].remove(Integer.valueOf(key));
    }
    // Check whether a key exists
    public boolean contains(int key) {
        int index = getHashValue(key);
        return buckets[index].contains(key);
    }
}

// Time Complexity :- O(n).worst case
// Space Complexity :- O(1).
