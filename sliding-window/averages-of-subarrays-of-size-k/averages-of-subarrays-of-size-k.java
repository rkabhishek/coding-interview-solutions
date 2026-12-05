// Averages of Subarrays of Size K (Sliding window, Easy)
// https://firecode.io/problems/java/averages-of-subarrays-of-size-k?ref=gh

public class Solution {
  public double[] averages(int[] arr, int k) {
    int n = arr.length;
    double[] avg = new double[n - k + 1];

    double widowSum = 0;
    for (int i = 0; i < k; i++) {
        widowSum += arr[i];
    }

    int c = 0;
    avg[c++] = widowSum / k;

    for (int i = 1; i <= n - k; i++) {
        widowSum -= arr[i - 1];
        widowSum += arr[i + k - 1];
        avg[c++] = widowSum / k;
    }

    return avg;
  }
}
