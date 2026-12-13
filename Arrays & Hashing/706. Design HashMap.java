/*********************************************** JAVA **************************************************/

// Optimal Solution - 

class MyHashMap {
    // Array to store values using keys as indices
    private int[] vec;
    // Maximum supported key range
    private int size;
    public MyHashMap() {
        size = 1000001;
        // Initialize the array
        vec = new int[size];
        // -1 represents an absent key
        Arrays.fill(vec, -1);
    }
    // Insert or update a key-value pair
    public void put(int key, int value) {
        vec[key] = value;
    }
    // Return the value associated with the key
    public int get(int key) {
        return vec[key];
    }
    // Remove a key by marking its position as empty
    public void remove(int key) {
        vec[key] = -1;
    }
}

// Time Complexity :- O(k). size of array.
// Space Complexity :- O(n).
