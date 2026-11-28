// Intersection of Two Arrays (Binary search, Easy)
// https://firecode.io/problems/java/intersection-of-two-arrays?ref=gh
// Solved 2026-11-28

import java.util.HashSet;
import java.util.Set;

public class Solution {

      public int[] intersection(int[] nums1, int[] nums2) {

        Set<Integer> set = new HashSet<>();

        int[] smaller;
        int[] larger;
        if (nums1.length < nums2.length) {
            smaller = nums1;
            larger = nums2;
        } else {
            smaller = nums2;
            larger = nums1;
        }

        for (int n : smaller) {
            set.add(n);
        }

        Set<Integer> common = new HashSet<>();
        for (int n : larger) {
            if (set.contains(n)) {
                common.add(n);
            }
        }

        int[] result = new int[common.size()];

        int i = 0;
        for (int n : common) {
            result[i] = n;
            i++;
        }

        return result;
    }
}
