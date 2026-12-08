// Two Sum (Array, Easy)
// https://firecode.io/problems/java/two-sum?ref=gh

import java.util.HashMap;
import java.util.Map;

public class Solution {
  public static int[] twoSum(int[] arr, int target) {
    Map<Integer, Integer> seen = new HashMap<>();

    for (int i = 0; i < arr.length; i++) {
        if (seen.containsKey(target - arr[i])) {
            return new int[]{seen.get(target - arr[i]), i};
        }

        seen.put(arr[i], i);
    }

    return new int[]{};
  }
}
