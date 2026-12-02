// Max Consecutive Ones (Array, Easy)
// https://firecode.io/problems/java/max-consecutive-ones?ref=gh
// Solved 2026-12-03

public class Solution {

  public int findMaxConsecutiveOnes(int[] nums) {
    int maxLength = 0;
    int currLength = 0;

    for (int num : nums) {
        if (num == 1) {
            currLength++;
        } else {
            maxLength = Math.max(maxLength, currLength);
            currLength = 0;
        }
    }
    
    maxLength = Math.max(maxLength, currLength);
    
    return maxLength;
  }
}
