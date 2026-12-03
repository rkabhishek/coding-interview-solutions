// Ransom Note (Hash map, Easy)
// https://firecode.io/problems/java/ransom-note?ref=gh
// Solved 2026-12-03

import java.util.*;

public class Solution {

  public boolean canConstruct(String ransomNote, String magazine) {
    int[] magLetterCount = new int[26];
    for (int i = 0; i < magazine.length(); i++) {
        char ch = magazine.charAt(i);
        magLetterCount[ch - 'a']++;
    }
    
    for (int i = 0; i < ransomNote.length(); i++) {
        char ch = ransomNote.charAt(i);
        if (magLetterCount[ch - 'a'] == 0) {
            return false;
        }
        magLetterCount[ch - 'a']--;
    }
    
    return true;

    
  }
}
