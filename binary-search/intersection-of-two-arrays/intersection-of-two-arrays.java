// Intersection of Two Arrays (Binary search, Easy)
// https://firecode.io/problems/java/intersection-of-two-arrays?ref=gh
// Solved 2026-12-01

import java.util.HashSet;
import java.util.Set;

public class Solution {

  public int[] intersection(int[] nums1, int[] nums2) {
    Set<Integer> common = new HashSet<>();
    
    Set<Integer> set = new HashSet<>();
    for (int num : nums1) {
        set.add(num);
    }

    for (int num : nums2) {
        if (set.contains(num)) {
            common.add(num);
        }
    }

    return common.stream().mapToInt(Integer::intValue).toArray();
  }
}
