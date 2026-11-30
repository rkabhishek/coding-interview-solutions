// Is Unique (String, Easy)
// https://firecode.io/problems/java/is-unique?ref=gh
// Solved 2026-12-01

import java.util.HashSet;
import java.util.Set;

public class Solution {
  public boolean areAllAsciiCharactersUnique(String str) {
    Set<Character> seen = new HashSet<>();
        
    for (int i = 0; i < str.length(); i++) {
        char ch = str.charAt(i);
        
        if (!seen.add(ch)) {
            return false;
        }
    }
    
    return true;
  }
}
