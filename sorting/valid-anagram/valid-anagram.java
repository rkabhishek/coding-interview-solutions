// Valid Anagram (Sorting, Easy)
// https://firecode.io/problems/java/valid-anagram?ref=gh
// Solved 2026-12-02

import java.util.*;

public class Solution {
  public boolean isAnagram(String s, String t) {
    if (s.length() != t.length()) {
            return false;
    }

    char[] sArray = s.toCharArray();
    char[] tArray = t.toCharArray();

    Arrays.sort(sArray);
    Arrays.sort(tArray);

    return Arrays.equals(sArray, tArray);
  }
}
