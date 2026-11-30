// Contains Duplicate (Sorting, Easy)
// https://firecode.io/problems/java/contains-duplicate?ref=gh
// Solved 2026-11-30

import java.util.HashSet;
import java.util.Set;

public class Solution {

  public boolean containsDuplicate(int[] nums) {
    Set<Integer> set = new HashSet<>();
        
    for (int num : nums) {
        if (!set.add(num)) {
            return true;
        }
    }
    
    return false;
  }
}
