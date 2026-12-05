// Maximum Sum Subarray of Size K (Sliding window, Easy)
// https://firecode.io/problems/java/maximum-sum-subarray-of-size-k?ref=gh

public class Solution {
  public int maxSum(int[] arr, int k) {
    int sum = 0;
    int n = arr.length;
    for (int i = 0; i <= k - 1; i++) {
        sum += arr[i];
    }

    int max = sum;
    
    for (int i = 1; i <= n - k; i++) {
        sum -= arr[i - 1];
        sum += arr[i + k - 1];
        
        max = Math.max(max, sum);
    }
    
    return max;
  }
}
