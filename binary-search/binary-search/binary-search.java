// Binary search (Binary search, Easy)
// https://firecode.io/problems/java/binary-search?ref=gh
// Solved 2026-11-28

public class Solution {
  public Boolean binarySearch(int[] arr, int n) {
    int low = 0;
    int high = arr.length - 1;

    while (low <= high) {
      int mid = (low + high) / 2;
      
      if (arr[mid] == n) {
        return true;
      } else if (arr[mid] < n) {
        low = mid + 1;
      } else {
        high = mid - 1;
      }
    }

    return false;

  }
}
