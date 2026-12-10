// Two Sum (Array, Easy)
// https://firecode.io/problems/java/two-sum?ref=gh

import java.util.HashMap;
import java.util.Map;

public class Solution {
  public static int[] twoSum(int[] arr, int target) {
    Map<Integer, Integer> numToIndex = new HashMap<>();
    for (int i = 0; i < arr.length; i++) {
        if (numToIndex.containsKey(target - arr[i])) {
            int j = numToIndex.get(target - arr[i]);
            return new int[]{j, i};
        }

        numToIndex.put(arr[i], i);
    }

    return new int[]{};
  }
}
