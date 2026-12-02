// Valid Anagram (Sorting, Easy)
// https://firecode.io/problems/java/valid-anagram?ref=gh
// Solved 2026-12-02

import java.util.*;

public class Solution {
  public boolean isAnagram(String s, String t) {
    if (s.length() != t.length()) {
            return false;
    }

    int len = s.length();

    int[] sCount = new int[26];
    int[] tCount = new int[26];

    for (int i = 0; i < len; i++) {
        char charS = s.charAt(i);
        char charT = t.charAt(i);
        sCount[charS - 'a']++;
        tCount[charT - 'a']++;
    }

    for (int i = 0; i < 26; i++) {
        if (sCount[i] != tCount[i]) {
            return false;
        }
    }
    
    return true;
  }
}
