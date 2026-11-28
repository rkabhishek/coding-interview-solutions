// Max Consecutive Ones (Array, Easy)
// https://firecode.io/problems/java/max-consecutive-ones?ref=gh
// Solved 2026-11-28

public class Solution {

  public int findMaxConsecutiveOnes(int[] nums) {
    int maxStreakLength = 0;
    int currentStreakLength = 0;

    for (int num : nums) {
        if (num == 1) {
            currentStreakLength++;
        } else {
            maxStreakLength = Math.max(maxStreakLength, currentStreakLength);
            currentStreakLength = 0;
        }
    }
    
    // if the array ends with 1, the streak should be considered for calculating maxStreakLength too
    maxStreakLength = Math.max(maxStreakLength, currentStreakLength);

    return maxStreakLength;
  }
}
