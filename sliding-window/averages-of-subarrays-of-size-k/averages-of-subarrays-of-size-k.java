// Averages of Subarrays of Size K (Sliding window, Easy)
// https://firecode.io/problems/java/averages-of-subarrays-of-size-k?ref=gh

public class Solution {
  public double[] averages(int[] arr, int k) {
    double windowSum = 0;
    for (int i = 0; i <= k - 1; i++) {
        windowSum += arr[i];
    }

    int n = arr.length;
    double[] avg = new double[n - k + 1];
    avg[0] = windowSum / k;
    
    for (int i = 1; i <= n - k; i++) {
        windowSum -= arr[i - 1];
        windowSum += arr[i + k - 1];
        avg[i] = windowSum / k;
    }
    
    return avg;
  }
}
