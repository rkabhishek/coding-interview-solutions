// Averages of Subarrays of Size K (Sliding window, Easy)
// https://firecode.io/problems/java/averages-of-subarrays-of-size-k?ref=gh
// Solved 2026-12-04

public class Solution {
  public double[] averages(int[] arr, int k) {
    int n = arr.length;
    int subArrayCount = n - k + 1;

    double[] subArrayAvg = new double[subArrayCount];

    double sum = 0;
    for (int i = 0; i < k; i++) {
      sum += arr[i];
    }

    subArrayAvg[0] = sum / k;

    for (int i = 1; i <= n - k; i++) {
      sum = sum - arr[i - 1];
      sum = sum + arr[i + k - 1];
      subArrayAvg[i] = sum / k;
    }

    return subArrayAvg;
  }
}
