// Unique Number (Array, Easy)
// https://firecode.io/problems/java/unique-number?ref=gh
// Solved 2026-12-03

import java.util.HashMap;
import java.util.Map;

public class Solution {
  public int uniqueNumber(int[] arr) {
    Map<Integer, Integer> counts = new HashMap<>();
      for (int num : arr) {
          counts.put(num, counts.getOrDefault(num, 0) + 1);
      }

      for (int num : arr) {
          if (counts.get(num) == 1) {
              return num;
          }
      }

      throw new IllegalArgumentException("Array must have exactly one unique number");

  }
}
