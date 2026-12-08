// Missing Number (Math, Easy)
// https://firecode.io/problems/java/missing-number?ref=gh

public class Solution {

  public int missingNumber(int[] nums) {
    int sum = 0;
    for (int num : nums) {
        sum += num;
    }

    int n = nums.length;
    int expectedSum = (n * (n + 1)) / 2;

    return expectedSum - sum;
  }
}
