/*********************************************** JAVA **************************************************/

// Optimal Solution - Find the mountain peak using binary search, then perform binary search on both increasing and decreasing halves.
/* “A mountain array consists of two sorted regions. I first locate the peak using binary search, 
    then perform normal binary search on the ascending side and reverse binary search on the descending side.” */

class Solution {
    // Finds the peak index of the mountain array.
    // The left side is increasing and the right side is decreasing.
    public int peakIndexInMountainArray(MountainArray mountainArr) {
        int n = mountainArr.length();
        int l = 0;
        int r = n - 1;
        // Binary search to find the peak.
        while (l < r) {
            int mid = l + (r - l) / 2;
            // If the next element is greater,
            // the peak must be on the right side.
            if (mountainArr.get(mid) < mountainArr.get(mid + 1)) {
                l = mid + 1;
            } else {
                // Otherwise, the peak is at mid or on the left.
                r = mid;
            }
        }
        return l;
    }
    // Binary search on the increasing portion of the mountain.
    public int binarySearch(MountainArray mountainArr,int l, int r, int target) {
        int mid;
        while (l <= r) {
            mid = l + (r - l) / 2;
            // Target found.
            if (mountainArr.get(mid) == target) {
                return mid;
            // Current value is greater, search left.
            } else if (mountainArr.get(mid) > target) {
                r = mid - 1;
            // Current value is smaller, search right.
            } else {
                l = mid + 1;
            }
        }
        return -1;
    }
    // Binary search on the decreasing portion of the mountain.
    public int reverseBinarySearch(MountainArray mountainArr,int l, int r, int target) {
        int mid;
        while (l <= r) {
            mid = l + (r - l) / 2;
            // Target found.
            if (mountainArr.get(mid) == target) {
                return mid;
            // In a decreasing array, smaller values are on the right.
            } else if (mountainArr.get(mid) > target) {
                l = mid + 1;
            // Larger values are on the left.
            } else {
                r = mid - 1;
            }
        }
        return -1;
    }
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n = mountainArr.length();
        // Step 1: Find the peak index.
        int peakIndex = peakIndexInMountainArray(mountainArr);
        // Step 2: Search the increasing portion first.
        int idx = binarySearch(mountainArr, 0, peakIndex, target);
        // Step 3: If not found, search the decreasing portion.
        if (idx == -1) {
            return reverseBinarySearch(
                mountainArr, peakIndex, n - 1, target
            );
        }
        // Return the first occurrence found.
        return idx;
    }
}

// Time Complexity :- O(log n).
// Space Complexity :- O(1).
