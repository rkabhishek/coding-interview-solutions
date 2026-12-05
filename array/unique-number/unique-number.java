// Unique Number (Array, Easy)
// https://firecode.io/problems/java/unique-number?ref=gh

import java.util.HashMap;
import java.util.Map;

public class Solution {
  public int uniqueNumber(int[] arr) {
    Map<Integer, Integer> counts = new HashMap<>();

    for (int n : arr) {
        counts.put(n, counts.getOrDefault(n, 0) + 1);
    }

    for (int n : arr) {
        if (counts.get(n) == 1) {
            return n;
        }
    }

    throw new IllegalArgumentException("Array must have exactly one unique number");
  }
}
