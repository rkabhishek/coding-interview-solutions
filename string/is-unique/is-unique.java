// Is Unique (String, Easy)
// https://firecode.io/problems/java/is-unique?ref=gh
// Solved 2026-12-01

import java.util.HashSet;
import java.util.Set;

public class Solution {
  public boolean areAllAsciiCharactersUnique(String str) {
    int[] counts = new int[128];

    for (int i = 0; i < str.length(); i++) {
        char c = str.charAt(i);
        if (counts[c] > 0) {
            return false;
        }
        counts[c]++;
    }
    
    return true;
  }
}
